/*
 * Sample Identity Correlation Rule
 * Purpose: Demonstrates basic identity matching logic
 */

if (account.getAttribute("email") != null) {
    return account.getAttribute("email");
}

return null;
