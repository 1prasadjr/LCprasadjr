class Solution {
    public int passwordStrength(String password) {
        int len = password.length();
        int points = 0;
        boolean[] seen = new boolean[128];

        for(int i = 0; i < len; i++){
            char ch = password.charAt(i);

            if(ch == ' ' || seen[ch]){
                continue;
            }

            seen[ch] = true;

            if (ch >= 'a' && ch <= 'z') {
                    points += 1;
            } else if (ch >= 'A' && ch <= 'Z') {
                    points += 2;
            }else if (ch >= '0' && ch <= '9') {
                    points += 3;
            }else {
                    points += 5;
            }
        }
        return points;
    }
}

// Time Complexity => O(n)
// Space Complexity => O(1)

// ASCII codes:
// Digits (48–57)
// Uppercase Letters (65–90)
// Lowercase Letters (97–122)
// Space & Symbols (32–47, 58–64, 91–96, 123–126)

