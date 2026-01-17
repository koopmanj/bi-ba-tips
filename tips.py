#!/usr/bin/env python3
"""
Bi-Ba-Tips: A simple tips management system
"""

import json
import os
import sys
from datetime import datetime
from typing import List, Dict, Optional


class TipsManager:
    """Manages tips storage, retrieval, and searching"""

    def __init__(self, data_file: str = "tips_data.json"):
        self.data_file = data_file
        self.tips = self._load_tips()

    def _load_tips(self) -> List[Dict]:
        """Load tips from JSON file"""
        if os.path.exists(self.data_file):
            try:
                with open(self.data_file, 'r') as f:
                    return json.load(f)
            except json.JSONDecodeError:
                return []
        return []

    def _save_tips(self):
        """Save tips to JSON file"""
        with open(self.data_file, 'w') as f:
            json.dump(self.tips, f, indent=2)

    def add_tip(self, content: str, category: str = "general", tags: List[str] = None):
        """Add a new tip"""
        tip = {
            "id": len(self.tips) + 1,
            "content": content,
            "category": category,
            "tags": tags or [],
            "created_at": datetime.now().isoformat()
        }
        self.tips.append(tip)
        self._save_tips()
        return tip

    def list_tips(self) -> List[Dict]:
        """List all tips"""
        return self.tips

    def search_tips(self, keyword: str) -> List[Dict]:
        """Search tips by keyword in content, category, or tags"""
        keyword_lower = keyword.lower()
        results = []

        for tip in self.tips:
            # Search in content
            if keyword_lower in tip['content'].lower():
                results.append(tip)
                continue

            # Search in category
            if keyword_lower in tip['category'].lower():
                results.append(tip)
                continue

            # Search in tags
            if any(keyword_lower in tag.lower() for tag in tip['tags']):
                results.append(tip)
                continue

        return results

    def filter_by_category(self, category: str) -> List[Dict]:
        """Filter tips by category"""
        return [tip for tip in self.tips if tip['category'].lower() == category.lower()]

    def filter_by_tag(self, tag: str) -> List[Dict]:
        """Filter tips by tag"""
        return [tip for tip in self.tips if tag.lower() in [t.lower() for t in tip['tags']]]

    def get_categories(self) -> List[str]:
        """Get list of all unique categories"""
        return sorted(list(set(tip['category'] for tip in self.tips)))

    def get_tags(self) -> List[str]:
        """Get list of all unique tags"""
        all_tags = []
        for tip in self.tips:
            all_tags.extend(tip['tags'])
        return sorted(list(set(all_tags)))


def display_tips(tips: List[Dict], title: str = "Tips"):
    """Display tips in a formatted manner"""
    if not tips:
        print("No tips found.")
        return

    print(f"\n{'=' * 60}")
    print(f"{title} ({len(tips)} found)")
    print('=' * 60)

    for tip in tips:
        print(f"\n[#{tip['id']}] {tip['category'].upper()}")
        print(f"  {tip['content']}")
        if tip['tags']:
            print(f"  Tags: {', '.join(tip['tags'])}")
        print(f"  Created: {tip['created_at'][:10]}")

    print()


def main():
    """Command-line interface"""
    manager = TipsManager()

    if len(sys.argv) < 2:
        print("Usage: python tips.py [command] [options]")
        print("\nCommands:")
        print("  add <tip> [--category CAT] [--tags TAG1,TAG2]")
        print("  list")
        print("  search <keyword>")
        print("  filter --category <category>")
        print("  filter --tag <tag>")
        print("  categories")
        print("  tags")
        sys.exit(1)

    command = sys.argv[1]

    if command == "add":
        if len(sys.argv) < 3:
            print("Error: Tip content required")
            sys.exit(1)

        content = sys.argv[2]
        category = "general"
        tags = []

        # Parse optional arguments
        i = 3
        while i < len(sys.argv):
            if sys.argv[i] == "--category" and i + 1 < len(sys.argv):
                category = sys.argv[i + 1]
                i += 2
            elif sys.argv[i] == "--tags" and i + 1 < len(sys.argv):
                tags = [tag.strip() for tag in sys.argv[i + 1].split(',')]
                i += 2
            else:
                i += 1

        tip = manager.add_tip(content, category, tags)
        print(f"✓ Tip #{tip['id']} added successfully!")
        display_tips([tip], "New Tip")

    elif command == "list":
        tips = manager.list_tips()
        display_tips(tips, "All Tips")

    elif command == "search":
        if len(sys.argv) < 3:
            print("Error: Search keyword required")
            sys.exit(1)

        keyword = sys.argv[2]
        tips = manager.search_tips(keyword)
        display_tips(tips, f"Search Results for '{keyword}'")

    elif command == "filter":
        if len(sys.argv) < 4:
            print("Error: Filter option required (--category or --tag)")
            sys.exit(1)

        filter_type = sys.argv[2]
        filter_value = sys.argv[3]

        if filter_type == "--category":
            tips = manager.filter_by_category(filter_value)
            display_tips(tips, f"Tips in category '{filter_value}'")
        elif filter_type == "--tag":
            tips = manager.filter_by_tag(filter_value)
            display_tips(tips, f"Tips tagged with '{filter_value}'")
        else:
            print("Error: Unknown filter type. Use --category or --tag")
            sys.exit(1)

    elif command == "categories":
        categories = manager.get_categories()
        if categories:
            print("\nAvailable categories:")
            for cat in categories:
                count = len(manager.filter_by_category(cat))
                print(f"  - {cat} ({count} tips)")
        else:
            print("No categories found.")

    elif command == "tags":
        tags = manager.get_tags()
        if tags:
            print("\nAvailable tags:")
            for tag in tags:
                count = len(manager.filter_by_tag(tag))
                print(f"  - {tag} ({count} tips)")
        else:
            print("No tags found.")

    else:
        print(f"Error: Unknown command '{command}'")
        sys.exit(1)


if __name__ == "__main__":
    main()
