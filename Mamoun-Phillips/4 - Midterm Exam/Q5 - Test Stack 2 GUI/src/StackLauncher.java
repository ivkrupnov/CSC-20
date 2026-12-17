/*
 * =====================================================================================
 *  StackLauncher.java  -  starts the Stack GUI
 * =====================================================================================
 *  WHAT THIS FILE DOES
 *    Prints some app info to the console, applies the native look-and-feel, and then
 *    creates a StackGUI window object (see StackGUI.java for the stack itself).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/4 - Midterm Exam/Q5 - Test Stack 2 GUI"
 *    javac -d out src/*.java
 *    java -cp out StackLauncher
 * =====================================================================================
 */
import javax.swing.*;                                              // SwingUtilities, UIManager, JOptionPane, ToolTipManager

/**
 * Stack GUI Application Launcher
 * This class contains the main method to launch the Stack GUI application
 *
 * Features:
 * - Sets system look and feel for native appearance
 * - Handles any startup errors gracefully
 * - Provides application metadata
 *
 * @author Stack Tutorial
 * @version 1.0
 */
public class StackLauncher {

    // Application constants
    private static final String APP_NAME = "Stack Data Structure GUI";
    private static final String APP_VERSION = "1.0";
    private static final String APP_AUTHOR = "Stack Tutorial";

    /**
     * Main method - Entry point of the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Print application info to console
        printApplicationInfo();

        // Set system look and feel for native appearance
        setSystemLookAndFeel();

        // Launch the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {                // anonymous Runnable: code to run later on the Swing thread
            @Override
            public void run() {
                try {
                    // Create and display the main GUI
                    StackGUI stackGUI = new StackGUI();            // OBJECT CREATED: the window (and its empty stack)
                    stackGUI.setVisible(true);                     // show the window

                    System.out.println("Stack GUI application launched successfully!");

                } catch (Exception e) {
                    // Handle any unexpected errors during GUI creation
                    handleStartupError(e);
                }
            }
        });
    }

    /**
     * Print application information to console
     */
    private static void printApplicationInfo() {
        System.out.println("=====================================");  // banner printed to the console before the window opens
        System.out.println("  " + APP_NAME);
        System.out.println("  Version: " + APP_VERSION);       // APP_VERSION / APP_AUTHOR are the constants at the top
        System.out.println("  Author: " + APP_AUTHOR);
        System.out.println("=====================================");
        System.out.println("Starting application...");         // println() with no text = an empty line
        System.out.println();

        // Print feature list
        System.out.println("Features included:");              // list of what the GUI can do
        System.out.println("• Dynamic stack size configuration");
        System.out.println("• Push, Pop, Peek, and Clear operations");
        System.out.println("• Visual stack representation");
        System.out.println("• Real-time operation logging");
        System.out.println("• Error handling and validation");
        System.out.println("• Keyboard shortcuts (Enter key support)");
        System.out.println();
    }

    /**
     * Set the system look and feel for native appearance
     */
    private static void setSystemLookAndFeel() {
        try {
            // Set system look and feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());  // use the Mac/Windows look instead of Java's default
            System.out.println("System look and feel applied successfully.");

        } catch (ClassNotFoundException e) {                   // each catch handles one way setLookAndFeel can fail;
            System.err.println("Look and feel class not found: " + e.getMessage());  // the program keeps going with the default look
        } catch (InstantiationException e) {
            System.err.println("Could not instantiate look and feel: " + e.getMessage());
        } catch (IllegalAccessException e) {
            System.err.println("Could not access look and feel: " + e.getMessage());
        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("Look and feel not supported: " + e.getMessage());
        }

        // Set additional UI properties for better appearance
        setUIProperties();
    }

    /**
     * Set additional UI properties for enhanced appearance
     */
    private static void setUIProperties() {
        // Enable anti-aliasing for better text rendering
        System.setProperty("awt.useSystemAAFontSettings", "on");  // smoother text on some systems
        System.setProperty("swing.aatext", "true");

        // Set tooltip delay and duration
        ToolTipManager.sharedInstance().setInitialDelay(500);  // tooltip appears after 0.5 s
        ToolTipManager.sharedInstance().setDismissDelay(10000);  // ...and stays for 10 s

        // Improve menu appearance on some systems
        UIManager.put("Menu.useMenuBarBackgroundForTopLevel", Boolean.TRUE);  // cosmetic menu setting

        System.out.println("UI properties configured for optimal appearance.");
    }

    /**
     * Handle startup errors gracefully
     * @param e The exception that occurred during startup
     */
    private static void handleStartupError(Exception e) {
        String errorMessage = "Failed to start the Stack GUI application.\n\n" +  // message shown in the console and in a dialog
                "Error: " + e.getMessage() + "\n\n" +
                "Please ensure you have Java Swing support installed\n" +
                "and try running the application again.";

        System.err.println("STARTUP ERROR:");                  // System.err = the error stream (red in some consoles)
        System.err.println(errorMessage);
        e.printStackTrace();                                   // full details of where the error happened

        // Show error dialog if possible
        try {
            JOptionPane.showMessageDialog(                     // pop-up error box:
                    null,                                      // no parent window
                    errorMessage,
                    "Startup Error - " + APP_NAME,
                    JOptionPane.ERROR_MESSAGE                  // red error icon
            );
        } catch (Exception dialogError) {                      // even the dialog failed (e.g. no screen)
            System.err.println("Could not display error dialog: " + dialogError.getMessage());
        }

        // Exit with error code
        System.exit(1);
    }

    /**
     * Get application name
     * @return The application name
     */
    public static String getApplicationName() {
        return APP_NAME;
    }

    /**
     * Get application version
     * @return The application version
     */
    public static String getApplicationVersion() {
        return APP_VERSION;
    }

    /**
     * Get application author
     * @return The application author
     */
    public static String getApplicationAuthor() {
        return APP_AUTHOR;
    }

    /**
     * Alternative main method for command line with parameters
     * Supports basic command line arguments for debugging
     * @param args Command line arguments
     */
    public static void launchWithArgs(String[] args) {
        // Parse command line arguments if needed
        // (Note: main() never calls this method, so these flags are only used if you call it yourself.)
        boolean debugMode = false;                                 // set by -debug / --debug
        boolean verboseMode = false;                               // set by -verbose / --verbose

        for (String arg : args) {                                  // look at each command-line word
            switch (arg.toLowerCase()) {                           // switch on a String (case-insensitive here)
                case "-debug":                                 // -debug or --debug turns on debug mode
                case "--debug":
                    debugMode = true;
                    break;
                case "-verbose":                               // -verbose or --verbose prints extra messages
                case "--verbose":
                    verboseMode = true;
                    break;
                case "-help":                                  // -help prints the usage text and stops
                case "--help":
                    printHelpMessage();
                    return;
                case "-version":                               // -version prints the name and version and stops
                case "--version":
                    System.out.println(APP_NAME + " " + APP_VERSION);
                    return;
            }
        }

        if (debugMode) {                                       // act on the flags found above
            System.out.println("Debug mode enabled.");
            System.setProperty("java.util.logging.config.file", "logging.properties");  // use a logging config file (debug mode only)
        }

        if (verboseMode) {
            System.out.println("Verbose mode enabled.");
        }

        // Launch normally
        main(args);
    }

    /**
     * Print help message for command line usage
     */
    private static void printHelpMessage() {
        System.out.println("Usage: java StackLauncher [options]");  // each println prints one line of the help text
        System.out.println();
        System.out.println("Options:");
        System.out.println("  -help, --help       Show this help message");
        System.out.println("  -version, --version Show application version");
        System.out.println("  -debug, --debug     Enable debug mode");
        System.out.println("  -verbose, --verbose Enable verbose output");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("  java StackLauncher");
        System.out.println("  java StackLauncher --debug");
        System.out.println("  java StackLauncher --version");
    }
}