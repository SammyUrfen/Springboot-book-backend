#!/bin/bash

BASE_URL="http://localhost:8080"

echo "=== Creating Authors ==="

# Create authors and capture their IDs
echo "Creating Stephen King..."
curl -s -X POST "$BASE_URL/authors" -H "Content-Type: application/json" -d '{"name": "Stephen King", "age": 77}'
echo ""

echo "Creating J.K. Rowling..."
curl -s -X POST "$BASE_URL/authors" -H "Content-Type: application/json" -d '{"name": "J.K. Rowling", "age": 59}'
echo ""

echo "Creating George R.R. Martin..."
curl -s -X POST "$BASE_URL/authors" -H "Content-Type: application/json" -d '{"name": "George R.R. Martin", "age": 76}'
echo ""

echo "Creating Brandon Sanderson..."
curl -s -X POST "$BASE_URL/authors" -H "Content-Type: application/json" -d '{"name": "Brandon Sanderson", "age": 49}'
echo ""

echo "Creating Neil Gaiman..."
curl -s -X POST "$BASE_URL/authors" -H "Content-Type: application/json" -d '{"name": "Neil Gaiman", "age": 64}'
echo ""

echo "Creating Agatha Christie..."
curl -s -X POST "$BASE_URL/authors" -H "Content-Type: application/json" -d '{"name": "Agatha Christie", "age": 85}'
echo ""

echo "Creating Isaac Asimov..."
curl -s -X POST "$BASE_URL/authors" -H "Content-Type: application/json" -d '{"name": "Isaac Asimov", "age": 72}'
echo ""

echo "Creating Terry Pratchett..."
curl -s -X POST "$BASE_URL/authors" -H "Content-Type: application/json" -d '{"name": "Terry Pratchett", "age": 66}'
echo ""

echo "Creating Eiichiro Oda..."
curl -s -X POST "$BASE_URL/authors" -H "Content-Type: application/json" -d '{"name": "Eiichiro Oda", "age": 49}'
echo ""

echo "Creating Kentaro Miura..."
curl -s -X POST "$BASE_URL/authors" -H "Content-Type: application/json" -d '{"name": "Kentaro Miura", "age": 54}'
echo ""

echo ""
echo "=== Listing all authors ==="
curl -s "$BASE_URL/authors"
echo ""
echo ""

echo "=== Creating Books ==="

# Using existing authors: Maria Montgomery (1), tatsuki Fujimoto (52), Haruki Murakami (56)
# New authors will have sequential IDs starting from 57

# Books by Maria Montgomery (id: 1)
curl -s -X PUT "$BASE_URL/books/978-0-0001-0001-1" -H "Content-Type: application/json" -d '{"title": "The Old Manor", "author": {"id": 1}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0001-0001-2" -H "Content-Type: application/json" -d '{"title": "Whispers in Time", "author": {"id": 1}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0001-0001-3" -H "Content-Type: application/json" -d '{"title": "The Last Garden", "author": {"id": 1}}'
echo ""

# Books by Tatsuki Fujimoto (id: 52)
curl -s -X PUT "$BASE_URL/books/978-0-0052-0001-1" -H "Content-Type: application/json" -d '{"title": "Fire Punch Vol 1", "author": {"id": 52}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0052-0001-2" -H "Content-Type: application/json" -d '{"title": "Fire Punch Vol 2", "author": {"id": 52}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0052-0001-3" -H "Content-Type: application/json" -d '{"title": "Look Back", "author": {"id": 52}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0052-0001-4" -H "Content-Type: application/json" -d '{"title": "Goodbye Eri", "author": {"id": 52}}'
echo ""

# Books by Haruki Murakami (id: 56)
curl -s -X PUT "$BASE_URL/books/978-0-0056-0001-1" -H "Content-Type: application/json" -d '{"title": "Norwegian Wood", "author": {"id": 56}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0056-0001-2" -H "Content-Type: application/json" -d '{"title": "Kafka on the Shore", "author": {"id": 56}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0056-0001-3" -H "Content-Type: application/json" -d '{"title": "1Q84", "author": {"id": 56}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0056-0001-4" -H "Content-Type: application/json" -d '{"title": "The Wind-Up Bird Chronicle", "author": {"id": 56}}'
echo ""

# Books by Stephen King (will check ID after creation)
curl -s -X PUT "$BASE_URL/books/978-0-0057-0001-1" -H "Content-Type: application/json" -d '{"title": "The Shining", "author": {"id": 102}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0057-0001-2" -H "Content-Type: application/json" -d '{"title": "It", "author": {"id": 102}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0057-0001-3" -H "Content-Type: application/json" -d '{"title": "The Stand", "author": {"id": 102}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0057-0001-4" -H "Content-Type: application/json" -d '{"title": "Misery", "author": {"id": 102}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0057-0001-5" -H "Content-Type: application/json" -d '{"title": "Pet Sematary", "author": {"id": 102}}'
echo ""

# Books by J.K. Rowling
curl -s -X PUT "$BASE_URL/books/978-0-0058-0001-1" -H "Content-Type: application/json" -d '{"title": "Harry Potter and the Philosophers Stone", "author": {"id": 103}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0058-0001-2" -H "Content-Type: application/json" -d '{"title": "Harry Potter and the Chamber of Secrets", "author": {"id": 103}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0058-0001-3" -H "Content-Type: application/json" -d '{"title": "Harry Potter and the Prisoner of Azkaban", "author": {"id": 103}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0058-0001-4" -H "Content-Type: application/json" -d '{"title": "Harry Potter and the Goblet of Fire", "author": {"id": 103}}'
echo ""

# Books by George R.R. Martin
curl -s -X PUT "$BASE_URL/books/978-0-0059-0001-1" -H "Content-Type: application/json" -d '{"title": "A Game of Thrones", "author": {"id": 104}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0059-0001-2" -H "Content-Type: application/json" -d '{"title": "A Clash of Kings", "author": {"id": 104}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0059-0001-3" -H "Content-Type: application/json" -d '{"title": "A Storm of Swords", "author": {"id": 104}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0059-0001-4" -H "Content-Type: application/json" -d '{"title": "A Feast for Crows", "author": {"id": 104}}'
echo ""

# Books by Brandon Sanderson
curl -s -X PUT "$BASE_URL/books/978-0-0060-0001-1" -H "Content-Type: application/json" -d '{"title": "Mistborn: The Final Empire", "author": {"id": 105}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0060-0001-2" -H "Content-Type: application/json" -d '{"title": "The Way of Kings", "author": {"id": 105}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0060-0001-3" -H "Content-Type: application/json" -d '{"title": "Words of Radiance", "author": {"id": 105}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0060-0001-4" -H "Content-Type: application/json" -d '{"title": "Oathbringer", "author": {"id": 105}}'
echo ""

# Books by Neil Gaiman
curl -s -X PUT "$BASE_URL/books/978-0-0061-0001-1" -H "Content-Type: application/json" -d '{"title": "American Gods", "author": {"id": 106}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0061-0001-2" -H "Content-Type: application/json" -d '{"title": "Coraline", "author": {"id": 106}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0061-0001-3" -H "Content-Type: application/json" -d '{"title": "The Graveyard Book", "author": {"id": 106}}'
echo ""

# Books by Agatha Christie
curl -s -X PUT "$BASE_URL/books/978-0-0062-0001-1" -H "Content-Type: application/json" -d '{"title": "Murder on the Orient Express", "author": {"id": 107}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0062-0001-2" -H "Content-Type: application/json" -d '{"title": "And Then There Were None", "author": {"id": 107}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0062-0001-3" -H "Content-Type: application/json" -d '{"title": "The ABC Murders", "author": {"id": 107}}'
echo ""

# Books by Isaac Asimov
curl -s -X PUT "$BASE_URL/books/978-0-0063-0001-1" -H "Content-Type: application/json" -d '{"title": "Foundation", "author": {"id": 108}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0063-0001-2" -H "Content-Type: application/json" -d '{"title": "I, Robot", "author": {"id": 108}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0063-0001-3" -H "Content-Type: application/json" -d '{"title": "The Caves of Steel", "author": {"id": 108}}'
echo ""

# Books by Terry Pratchett
curl -s -X PUT "$BASE_URL/books/978-0-0064-0001-1" -H "Content-Type: application/json" -d '{"title": "Good Omens", "author": {"id": 109}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0064-0001-2" -H "Content-Type: application/json" -d '{"title": "The Colour of Magic", "author": {"id": 109}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0064-0001-3" -H "Content-Type: application/json" -d '{"title": "Mort", "author": {"id": 109}}'
echo ""

# Books by Eiichiro Oda
curl -s -X PUT "$BASE_URL/books/978-0-0065-0001-1" -H "Content-Type: application/json" -d '{"title": "One Piece Vol 1", "author": {"id": 110}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0065-0001-2" -H "Content-Type: application/json" -d '{"title": "One Piece Vol 2", "author": {"id": 110}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0065-0001-3" -H "Content-Type: application/json" -d '{"title": "One Piece Vol 3", "author": {"id": 110}}'
echo ""

# Books by Kentaro Miura
curl -s -X PUT "$BASE_URL/books/978-0-0066-0001-1" -H "Content-Type: application/json" -d '{"title": "Berserk Vol 1", "author": {"id": 111}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0066-0001-2" -H "Content-Type: application/json" -d '{"title": "Berserk Vol 2", "author": {"id": 111}}'
echo ""
curl -s -X PUT "$BASE_URL/books/978-0-0066-0001-3" -H "Content-Type: application/json" -d '{"title": "Berserk Vol 3", "author": {"id": 111}}'
echo ""

echo ""
echo "=== Done! ==="
echo ""
echo "Fetching all books..."
curl -s "$BASE_URL/books"
echo ""

