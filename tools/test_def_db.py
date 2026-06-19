import sqlite3

conn = sqlite3.connect("output/def.db")
cur = conn.cursor()

print("Design:")
print(cur.execute(
    "SELECT * FROM design"
).fetchone())

print()

print("Pin count:")
print(cur.execute(
    "SELECT COUNT(*) FROM pins"
).fetchone()[0])

print()

print("Component count:")
print(cur.execute(
    "SELECT COUNT(*) FROM components"
).fetchone()[0])

print()

print("Net count:")
print(cur.execute(
    "SELECT COUNT(*) FROM nets"
).fetchone()[0])

conn.close()