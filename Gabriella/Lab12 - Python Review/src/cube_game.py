# Lab Practice 12 option 2: the Pygame "move a cube" game. Arrow keys or WASD move the cube, a mouse click
# moves it to where you clicked, Esc or closing the window quits. If Pygame isn't installed, it prints the
# outline (which Pygame tools are used for what) instead, which is the mock-up the lab asks for.
#
# Run (from the CSC-20 folder):
#   cd "Gabriella/Lab12 - Python Review/src"
#   python3 cube_game.py
# (For the real window, once: python3 -m pip install pygame)

OUTLINE = """Plan for the cube game, and the Pygame tool for each part:
 1. Start Pygame and open a window ........ pygame.init(), pygame.display.set_mode((640, 480))
 2. The cube is a rectangle ................ pygame.Rect(x, y, 40, 40)
 3. Game loop, ~60 times a second .......... while running: ... clock.tick(60) with pygame.time.Clock()
 4. Read events (quit, mouse clicks) ....... for event in pygame.event.get(): QUIT, MOUSEBUTTONDOWN
 5. Keys held down move the cube ........... pygame.key.get_pressed() with K_LEFT/K_a, K_RIGHT/K_d, ...
 6. Keep the cube on screen ................ cube.clamp_ip(screen.get_rect())
 7. Draw: clear, draw the cube, show it .... screen.fill(), pygame.draw.rect(), pygame.display.flip()
 8. Quit cleanly ........................... pygame.quit()"""

SPEED = 5                 # pixels per frame
SIZE = 40                 # cube width and height


def main():
    try:
        import pygame     # imported here so the file still runs (and prints the plan) without Pygame
    except ImportError:
        print(OUTLINE)
        print("\nPygame is not installed, so this is the outline only. Install it with: python3 -m pip install pygame")
        return

    pygame.init()
    screen = pygame.display.set_mode((640, 480))
    pygame.display.set_caption("Move the cube: arrows/WASD or click")
    clock = pygame.time.Clock()
    cube = pygame.Rect(300, 220, SIZE, SIZE)

    running = True
    while running:
        for event in pygame.event.get():
            if event.type == pygame.QUIT or (event.type == pygame.KEYDOWN and event.key == pygame.K_ESCAPE):
                running = False
            elif event.type == pygame.MOUSEBUTTONDOWN:
                cube.center = event.pos                       # jump to the click

        keys = pygame.key.get_pressed()                       # keys held down right now
        cube.x += SPEED * ((keys[pygame.K_RIGHT] or keys[pygame.K_d]) - (keys[pygame.K_LEFT] or keys[pygame.K_a]))
        cube.y += SPEED * ((keys[pygame.K_DOWN] or keys[pygame.K_s]) - (keys[pygame.K_UP] or keys[pygame.K_w]))
        cube.clamp_ip(screen.get_rect())                      # stay inside the window

        screen.fill((30, 30, 40))                             # background
        pygame.draw.rect(screen, (80, 200, 120), cube)        # the cube
        pygame.display.flip()                                 # show this frame
        clock.tick(60)                                        # 60 frames per second

    pygame.quit()


if __name__ == "__main__":
    main()
