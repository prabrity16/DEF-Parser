from parser.parse_def import parse_def

data = parse_def(
    "benchmarks/ispd18_test5.input.def"
)

print()

print("VERSION")
print(data.version)

print()

print("DESIGN")
print(data.design)

print()
print("PINS")

for p in data.pins:

    print(p)


print()

print("ROWS")

for r in data.rows:

    print(r)
print()

print()

print("TRACKS")

for t in data.tracks:

    print(t)

print("COMPONENTS")


for c in data.components:

    print(c)

print()

print("NETS")

for n in data.nets:

    print(n)


print("Pins:", len(data.pins))
print("Rows:", len(data.rows))
print("Tracks:", len(data.tracks))
print("Components:", len(data.components))
print("Nets:", len(data.nets))  

