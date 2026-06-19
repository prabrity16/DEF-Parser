import json
import sqlite3

# Load JSON
with open("output/def.json", "r") as f:
    data = json.load(f)

# Create DB
conn = sqlite3.connect("output/def.db")
cur = conn.cursor()

# Remove old tables
cur.execute("DROP TABLE IF EXISTS design")
cur.execute("DROP TABLE IF EXISTS pins")
cur.execute("DROP TABLE IF EXISTS rows")
cur.execute("DROP TABLE IF EXISTS tracks")
cur.execute("DROP TABLE IF EXISTS components")
cur.execute("DROP TABLE IF EXISTS nets")
cur.execute("DROP TABLE IF EXISTS connections")

# --------------------------------------------------
# DESIGN
# --------------------------------------------------

cur.execute("""
CREATE TABLE design(
    name TEXT,
    version TEXT,
    units INTEGER
)
""")

cur.execute(
    "INSERT INTO design VALUES (?, ?, ?)",
    (
        data["design"],
        data["version"],
        int(data["units"])
    )
)

# --------------------------------------------------
# PINS
# --------------------------------------------------

cur.execute("""
CREATE TABLE pins(
    name TEXT PRIMARY KEY,
    net TEXT,
    direction TEXT,
    layer TEXT,
    orient TEXT,
    xl REAL,
    yl REAL,
    xh REAL,
    yh REAL,
    x REAL,
    y REAL
)
""")

for p in data["pins"]:

    cur.execute("""
    INSERT INTO pins
    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    """, (
        p["name"],
        p["net"],
        p["direction"],
        p["layer"],
        p["orient"],
        p["xl"],
        p["yl"],
        p["xh"],
        p["yh"],
        p["x"],
        p["y"]
    ))

# --------------------------------------------------
# COMPONENTS
# --------------------------------------------------

cur.execute("""
CREATE TABLE components(
    instance TEXT PRIMARY KEY,
    cell TEXT
)
""")

for c in data["components"]:

    cur.execute("""
    INSERT INTO components
    VALUES (?, ?)
    """, (
        c["instance"],
        c["cell"]
    ))

# --------------------------------------------------
# NETS
# --------------------------------------------------

cur.execute("""
CREATE TABLE nets(
    name TEXT PRIMARY KEY
)
""")

# --------------------------------------------------
# CONNECTIONS
# --------------------------------------------------

cur.execute("""
CREATE TABLE connections(
    net_name TEXT,
    object_name TEXT,
    pin_name TEXT
)
""")

for net in data["nets"]:

    cur.execute(
        "INSERT INTO nets VALUES (?)",
        (net["name"],)
    )

    for conn_item in net["connections"]:

        obj = conn_item[0]
        pin = conn_item[1]

        cur.execute("""
        INSERT INTO connections
        VALUES (?, ?, ?)
        """, (
            net["name"],
            obj,
            pin
        ))

# --------------------------------------------------
# ROWS
# --------------------------------------------------

if len(data["rows"]) > 0:

    sample = data["rows"][0]

    cols = ",".join(
        [f"{k} TEXT" for k in sample.keys()]
    )

    cur.execute(
        f"CREATE TABLE rows ({cols})"
    )

    for row in data["rows"]:

        placeholders = ",".join(
            ["?"] * len(row)
        )

        cur.execute(
            f"INSERT INTO rows VALUES ({placeholders})",
            tuple(str(v) for v in row.values())
        )

# --------------------------------------------------
# TRACKS
# --------------------------------------------------

if len(data["tracks"]) > 0:

    sample = data["tracks"][0]

    cols = ",".join(
        [f"{k} TEXT" for k in sample.keys()]
    )

    cur.execute(
        f"CREATE TABLE tracks ({cols})"
    )

    for tr in data["tracks"]:

        placeholders = ",".join(
            ["?"] * len(tr)
        )

        cur.execute(
            f"INSERT INTO tracks VALUES ({placeholders})",
            tuple(str(v) for v in tr.values())
        )

cur.execute(
    "CREATE INDEX idx_component_instance ON components(instance)"
)

cur.execute(
    "CREATE INDEX idx_net_name ON nets(name)"
)

cur.execute(
    "CREATE INDEX idx_connection_net ON connections(net_name)"
)

cur.execute(
    "CREATE INDEX idx_pin_name ON pins(name)"
)

conn.commit()
conn.close()

print("Created output/def.db")