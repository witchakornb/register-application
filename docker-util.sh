#!/bin/bash
# Docker utility commands for Register Application

usage() {
    cat << EOF
Register Application - Docker Utilities

Usage: ./docker-util.sh [command]

Commands:
    start       - Start database container
    stop        - Stop database container
    restart     - Restart database container
    logs        - Show database logs
    shell       - Open database shell (mariadb CLI)
    reset       - Reset database (delete all data)
    status      - Show container status
    clean       - Remove container and volume (careful!)
    help        - Show this help message

Examples:
    ./docker-util.sh start
    ./docker-util.sh logs
    ./docker-util.sh shell
EOF
}

CONTAINER_NAME="register-app-db"

start_db() {
    echo "📦 Starting database container..."
    docker-compose up -d
    echo "✅ Database started"
    sleep 2
    docker-compose ps
}

stop_db() {
    echo "⏹️  Stopping database container..."
    docker-compose stop
    echo "✅ Database stopped"
}

restart_db() {
    echo "🔄 Restarting database container..."
    docker-compose restart
    echo "✅ Database restarted"
    sleep 2
    docker-compose logs -n 20 mariadb
}

show_logs() {
    echo "📋 Database logs:"
    docker-compose logs -f mariadb
}

open_shell() {
    echo "🔌 Connecting to database..."
    DB_USER=${DB_USER:-reguser}
    DB_PASSWORD=${DB_PASSWORD:-regpassword}
    DB_NAME=${DB_NAME:-reg-system}
    docker exec -it $CONTAINER_NAME mariadb -u$DB_USER -p$DB_PASSWORD $DB_NAME
}

reset_db() {
    echo "⚠️  This will DELETE all database data!"
    read -p "Are you sure? (y/N) " -n 1 -r
    echo
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        echo "🗑️  Removing database data..."
        docker-compose down -v
        echo "✅ Database data deleted"
        echo "Starting fresh database..."
        docker-compose up -d
        echo "✅ Fresh database created"
    else
        echo "❌ Reset cancelled"
    fi
}

show_status() {
    echo "📊 Container status:"
    docker-compose ps
    echo ""
    echo "📊 Container stats:"
    docker stats --no-stream $CONTAINER_NAME 2>/dev/null || echo "Container not running"
}

clean_all() {
    echo "⚠️  This will REMOVE the container and all data!"
    read -p "Are you sure? (y/N) " -n 1 -r
    echo
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        echo "🗑️  Removing everything..."
        docker-compose down -v --remove-orphans
        echo "✅ Cleanup complete"
    else
        echo "❌ Cleanup cancelled"
    fi
}

# Check if docker-compose exists
if ! command -v docker-compose &> /dev/null; then
    echo "❌ docker-compose not found. Please install Docker Desktop."
    exit 1
fi

# Process commands
case "${1:-help}" in
    start)
        start_db
        ;;
    stop)
        stop_db
        ;;
    restart)
        restart_db
        ;;
    logs)
        show_logs
        ;;
    shell)
        open_shell
        ;;
    reset)
        reset_db
        ;;
    status)
        show_status
        ;;
    clean)
        clean_all
        ;;
    help|*)
        usage
        ;;
esac
