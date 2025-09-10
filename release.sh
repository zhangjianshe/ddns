#!/bin/bash

# Extract current version from main.go
CURRENT_VERSION=$(cat VERSION.txt)

# Increment version (assuming semantic versioning)
IFS='.' read -r MAJOR MINOR PATCH <<< "$CURRENT_VERSION"

# Increment patch version
NEW_PATCH=$((PATCH + 1))
NEW_VERSION="${MAJOR}.${MINOR}.${NEW_PATCH}"

# Update version in main.go
echo ${NEW_PATCH} > VERSION.txt

# Commit changes
git add VERSION.txt
git commit -m "Bump version to ${NEW_VERSION}"

# Push changes
git push -v origin

# Create and push tag
git tag  "v${NEW_VERSION}"
git push -v origin "v${NEW_VERSION}"

echo "Released version ${NEW_VERSION}"