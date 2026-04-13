#!/bin/bash
# Start database and run application

set -e

echo "=========================================="
echo "Register Application - Start Script"
echo "=========================================="

# Check if Docker is running
if ! docker ps > /dev/null 2>&1; then
    echo "❌ Docker is not running. Please start Docker Desktop and try again."
    exit 1
fi

# Check if .env file exists
if [ ! -f .env ]; then
    echo "⚠️  .env file not found. Creating from .env.example..."
    cp .env.example .env
    echo "✅ Created .env file. Please review and update if needed."
fi

echo ""
echo "📦 Starting database..."
docker-compose up -d

echo ""
echo "⏳ Waiting for database to be healthy..."
sleep 5

# Check database health
if docker exec register-app-db mariadb --user=reguser --password=regpassword -e "SELECT 1" > /dev/null 2>&1; then
    echo "✅ Database is ready!"
else
    echo "❌ Database failed to start. Check logs:"
    docker-compose logs mariadb
    exit 1
fi

echo ""
echo "🔨 Building and running application..."
./mvnw clean javafx:run

echo ""
echo "=========================================="
echo "Application stopped"
echo "=========================================="
