class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);
        int n = skill.length;
        int target = skill[0] + skill[n - 1];     
        long chemistry = 0;
        for (int i = 0, j = n - 1; i < j; i++, j--) {
            if (skill[i] + skill[j] != target) return -1;
            chemistry += (long) skill[i] * skill[j];
        }
        return chemistry;
    }
}