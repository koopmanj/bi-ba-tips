# Bi-Ba-Tips

A simple and practical tips management system for storing, organizing, and retrieving useful tips and advice.

## Features

- Store tips with categories and tags
- Search and filter tips by keyword, category, or tag
- Display tips in a formatted, easy-to-read manner
- Command-line interface for quick access

## Installation

```bash
# Clone the repository
git clone <repository-url>
cd bi-ba-tips

# No external dependencies required (uses Python standard library)
```

## Usage

```bash
# Add a tip
python tips.py add "Remember to commit often" --category git --tags version-control,best-practice

# List all tips
python tips.py list

# Search for tips
python tips.py search git

# Filter by category
python tips.py filter --category programming

# Filter by tag
python tips.py filter --tag productivity
```

## Data Storage

Tips are stored in a JSON file (`tips_data.json`) for easy portability and version control.

## License

MIT
