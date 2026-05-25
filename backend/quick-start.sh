#!/bin/bash

# Rule Engine - Quick Start Script
# This script helps you get started with Rule Engine

clear
echo "╔════════════════════════════════════════════════════════════════╗"
echo "║                                                                ║"
echo "║              RULE ENGINE - QUICK START SCRIPT                 ║"
echo "║                    Vue.js 3 + Spring Boot 3                   ║"
echo "║                                                                ║"
echo "╚════════════════════════════════════════════════════════════════╝"
echo ""

# Check prerequisites
echo "Checking prerequisites..."
echo ""

# Check Java
if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | awk -F'"' '{print $2}' | cut -d'.' -f1)
    echo "✅ Java installed (version: $JAVA_VERSION)"
else
    echo "❌ Java not found. Please install Java 17 or higher."
    exit 1
fi

# Check Maven
if command -v mvn &> /dev/null; then
    echo "✅ Maven installed"
else
    echo "❌ Maven not found. Please install Maven 3.6 or higher."
    exit 1
fi

# Check Node.js
if command -v node &> /dev/null; then
    NODE_VERSION=$(node -v)
    echo "✅ Node.js installed ($NODE_VERSION)"
else
    echo "❌ Node.js not found. Please install Node.js 18 or higher."
    exit 1
fi

# Check npm
if command -v npm &> /dev/null; then
    NPM_VERSION=$(npm -v)
    echo "✅ npm installed ($NPM_VERSION)"
else
    echo "❌ npm not found. Please install npm 9 or higher."
    exit 1
fi

echo ""
echo "╔════════════════════════════════════════════════════════════════╗"
echo "║                    SELECT STARTUP OPTION                       ║"
echo "╚════════════════════════════════════════════════════════════════╝"
echo ""
echo "1) Backend only (Spring Boot)"
echo "2) Frontend only (Vue.js + Vite)"
echo "3) Both (Backend + Frontend in separate terminals)"
echo "4) Docker (Using Docker Compose)"
echo "5) Build only (No startup)"
echo ""
read -p "Enter your choice (1-5): " choice

case $choice in
    1)
        echo ""
        echo "Starting Backend..."
        echo "Building project..."
        mvn clean install -DskipTests
        echo ""
        echo "✅ Backend ready at http://localhost:8080/api"
        echo ""
        mvn spring-boot:run
        ;;
    2)
        echo ""
        echo "Starting Frontend..."
        cd frontend
        echo "Installing dependencies..."
        npm install
        echo ""
        echo "✅ Frontend starting at http://localhost:5173"
        echo ""
        npm run dev
        ;;
    3)
        echo ""
        echo "Starting Both Backend and Frontend..."
        echo ""
        echo "⚠️  Open TWO terminals:"
        echo ""
        echo "Terminal 1 - Run Backend:"
        echo "  mvn clean install -DskipTests"
        echo "  mvn spring-boot:run"
        echo ""
        echo "Terminal 2 - Run Frontend:"
        echo "  cd frontend"
        echo "  npm install"
        echo "  npm run dev"
        echo ""
        echo "Access the application:"
        echo "  Frontend: http://localhost:5173"
        echo "  Backend:  http://localhost:8080/api"
        echo ""
        read -p "Press Enter to open Backend startup..."
        mvn clean install -DskipTests
        echo ""
        echo "✅ Ready! Now open another terminal and run:"
        echo "   cd frontend && npm install && npm run dev"
        echo ""
        echo "Starting Backend..."
        mvn spring-boot:run
        ;;
    4)
        echo ""
        if command -v docker-compose &> /dev/null; then
            echo "Starting Docker Compose..."
            docker-compose up --build
        else
            echo "❌ Docker Compose not found. Please install Docker."
            exit 1
        fi
        ;;
    5)
        echo ""
        echo "Building project..."
        mvn clean package -DskipTests
        cd frontend
        npm install
        npm run build
        echo ""
        echo "✅ Build complete!"
        echo "   Backend JAR: target/rule-engine-1.0.0.jar"
        echo "   Frontend dist: frontend/dist"
        ;;
    *)
        echo "Invalid choice. Exiting."
        exit 1
        ;;
esac
