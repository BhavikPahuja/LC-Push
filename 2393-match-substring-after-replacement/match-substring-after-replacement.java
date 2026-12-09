class Solution {

    boolean check(String curr, String sub, Map<Character, Set<Character>> mpp) {

        int n = curr.length();

        for (int i=0; i<n; i++) {

            char c1 = curr.charAt(i);
            char c2 = sub.charAt(i);

            if (c1 != c2) {

                if (!mpp.containsKey(c2)) {

                    return false;
                } else {

                    if (!mpp.get(c2).contains(c1)) {

                        return false;
                    }
                }
            }
        }

        return true;
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        Map<Character, Set<Character>> mpp = new HashMap<>();
        for (char m[] : mappings) {

            if (!mpp.containsKey(m[0])) {

                mpp.put(m[0], new HashSet<>());
            }

            mpp.get(m[0]).add(m[1]);
        }

        int n = s.length(), m = sub.length();
        String curr = s.substring(0, m);

        boolean ans = false;

        for (int i=m; i<n; i++) {

            ans = ans || check(curr, sub, mpp);
        
            curr = curr.substring(1) + s.charAt(i);
        }

        ans = ans || check(curr, sub, mpp);

        return ans;
    }
}