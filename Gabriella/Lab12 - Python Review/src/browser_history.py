# Lab Practice 7's browser history in Python: two stacks (Python lists with append/pop) for history and
# future pages. visit() rejects domains without a known ending and clears the future; back/forward move
# between the stacks; refresh shows the current site and clears the future; delete clears the history.
#
# Run (from the CSC-20 folder):
#   cd "Gabriella/Lab12 - Python Review/src"
#   python3 browser_history.py

ENDINGS = (".com", ".edu", ".org", ".gov", ".net", ".io", ".us", ".mil", ".co", ".info", ".dev", ".app", ".ai")


class Browser:
    def __init__(self):
        self.history = []          # stack: the last item is the top
        self.future = []
        self.current = None

    @staticmethod
    def is_valid(site):
        return " " not in site and not site.startswith(".") and any(
            site.endswith(e) and len(site) > len(e) for e in ENDINGS)

    def visit(self, site):
        if not self.is_valid(site):
            return False
        if self.current is not None:
            self.history.append(self.current)     # push
        self.current = site
        self.future.clear()                       # a new visit wipes the forward pages
        return True

    def back(self):
        if not self.history:                      # an empty list counts as False
            return False
        self.future.append(self.current)
        self.current = self.history.pop()         # pop the top
        return True

    def forward(self):
        if not self.future:
            return False
        self.history.append(self.current)
        self.current = self.future.pop()
        return True


def main():
    browser = Browser()
    while True:
        print(f"\nCurrent: {browser.current or '(none)'}")
        print("1. Visit  2. Back  3. Forward  4. History  5. Future  6. Refresh  7. Delete history  0. Quit")
        try:
            choice = input("Choice: ").strip()
        except EOFError:                          # input ran out
            print()
            break
        if choice == "0":
            break
        elif choice == "1":
            site = input("Website: ").strip().lower()
            print(f"Visiting {site}" if browser.visit(site) else f'Rejected: "{site}" is not a valid website.')
        elif choice == "2":
            print(f"Back to {browser.current}" if browser.back() else "No history to go back to.")
        elif choice == "3":
            print(f"Forward to {browser.current}" if browser.forward() else "No future pages.")
        elif choice == "4":
            print("History (newest first):", browser.history[::-1])     # [::-1] = reversed copy
        elif choice == "5":
            print("Future (next first):", browser.future[::-1])
        elif choice == "6":
            print(f"Refreshed: {browser.current or '(no page open)'}")
            browser.future.clear()
        elif choice == "7":
            browser.history.clear()
            print("History deleted.")


if __name__ == "__main__":
    main()
