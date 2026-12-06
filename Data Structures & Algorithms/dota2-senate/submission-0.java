class Solution {
    public String predictPartyVictory(String senate) {
        char[] arr = senate.toCharArray();
        int rCount = 0, dCount = 0;

        for (char c : arr) {
            if (c == 'R') rCount++;
            else dCount++;
        }

        int rBans = 0, dBans = 0;

        while (rCount > 0 && dCount > 0) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == 'R') {
                    if (rBans > 0) {
                        rBans--;
                        arr[i] = 'X'; // Banned
                        rCount--;
                    } else {
                        dBans++;
                    }
                } else if (arr[i] == 'D') {
                    if (dBans > 0) {
                        dBans--;
                        arr[i] = 'X'; // Banned
                        dCount--;
                    } else {
                        rBans++;
                    }
                }
            }
        }

        return rCount > 0 ? "Radiant" : "Dire";
    }
}
