class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>(wordList);
        if (!set.contains(endWord)) {
            return 0;
        }
        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        int pathlen = 1;

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String word = q.poll();
                if (word.equals(endWord)) {
                    return pathlen;
                }
                char[] array = word.toCharArray();
                for (int j = 0; j < array.length; j++) {
                    char c = array[j];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        array[j] = ch;
                        String newWord = new String(array);
                        if (set.contains(newWord)) {
                            q.offer(newWord);
                            set.remove(newWord);
                        }
                    }
                    array[j] = c;
                }
            }
            pathlen++;
        }
        return 0;
    }
}