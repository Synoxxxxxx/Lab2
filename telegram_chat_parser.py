"""Search Telegram chats by name using Telethon.

Usage:
    export TG_API_ID=<api_id>
    export TG_API_HASH=<api_hash>
    export TG_PHONE=<phone_number>
    python telegram_chat_parser.py <chat name>

The script will print IDs and titles of chats matching the provided name.
"""

import asyncio
import os
import sys

from telethon import TelegramClient


API_ID = int(os.environ["TG_API_ID"])
API_HASH = os.environ["TG_API_HASH"]
PHONE = os.environ.get("TG_PHONE")


async def main(chat_name: str) -> None:
    async with TelegramClient("chat_search", API_ID, API_HASH) as client:
        if PHONE:
            await client.start(phone=PHONE)
        dialogs = await client.get_dialogs()
        for dialog in dialogs:
            if chat_name.lower() in dialog.name.lower():
                print(f"{dialog.id}\t{dialog.name}")


if __name__ == "__main__":
    if len(sys.argv) < 2:
        print("Usage: python telegram_chat_parser.py <chat name>")
        sys.exit(1)
    asyncio.run(main(sys.argv[1]))
