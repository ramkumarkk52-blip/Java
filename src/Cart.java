// Added: troubleshooting notes for "git init" CommandNotFoundException and quick fix commands.
// Quick fixes:
// 1) Install Git for Windows: https://git-scm.com/download/win
//    OR (PowerShell as admin): winget install --id Git.Git -e --source winget
// 2) Use Git Bash (installed with Git) or add Git to your PATH and restart the terminal.
// 3) Verify installation: git --version
// 4) Initialize repository from project root:
//      cd "c:\Users\ramku\Documents\New folder\ECommerceCartSimulator"
//      git init
//      git add .
//      git commit -m "Initial commit"
// Alternatives: Use VS Code Source Control or GitHub Desktop if you prefer a GUI.
// Note: When pasting commands into PowerShell:
// - Quote paths that contain spaces, e.g. cd "C:\Users\ramku\Documents\New folder\ECommerceCartSimulator\src"
// - Use semicolons (;) or newlines to separate commands in PowerShell; do NOT use cmd's && here.
// - Do NOT paste // style comments into PowerShell. Use # for PowerShell comments or remove comments before pasting.
// Example sequence to install Git (may need Admin) and initialize repo:
//    # (Run PowerShell as Administrator)
//    winget install --id Git.Git -e --source winget
//    cd "C:\Users\ramku\Documents\New folder\ECommerceCartSimulator"
//    git --version
//    git init
//    git add .
//    git commit -m "Initial commit"
//
// Quick, copy-paste steps to fix "git : The term 'git' is not recognized..."
// NOTE: Run PowerShell as Administrator for installation steps when required.
//
// Option A — Install via winget (simplest, requires Windows 10/11 with winget):
//    # Open PowerShell as Administrator, then run:
//    winget install --id Git.Git -e --source winget
//    # After install, close and reopen PowerShell, then verify:
//    git --version
//
// Option B — Manual installer:
//    1) Download: https://git-scm.com/download/win
//    2) Run the installer and choose "Use Git from the Windows Command Prompt" (adds Git to PATH).
//    3) Close and reopen PowerShell, then verify:
//    git --version
//
// Option C — If Git is installed but not on PATH, add it for the current user (PowerShell):
//    # Replace path if your Git is installed elsewhere (e.g., "C:\Program Files\Git\cmd")
//    [Environment]::SetEnvironmentVariable("Path", $env:Path + ';C:\Program Files\Git\cmd', 'User')
//    # Close and reopen PowerShell, then verify:
//    git --version
//
// Troubleshooting notes:
// - Do NOT paste lines that include // comments into PowerShell; use the commands only.
// - PowerShell uses semicolons (;) or newlines to sequence commands; avoid cmd's && in older PS versions.
// - If winget isn't available, use the manual installer above.

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Product> items = new ArrayList<>();

    public void addProduct(Product product) {
        items.add(product);
        System.out.println(product.getName() + " added to cart.");
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        for (Product p : items) {
            System.out.println(p.getDetails());
        }
    }

    public double getTotal() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }

    public List<Product> getItems() {
        return items;
    }

    public void clearCart() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
