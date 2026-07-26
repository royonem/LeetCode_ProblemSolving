package problems.unsolved;

public class LeetCode_5_PalindromicSubstring {
    // y y a y y d d d a r b r d f w r a c e c a r b d a d b
    // y y b b y y r a c e c a r y
    // y y b b y y o
    /* Thought Process:
    Initial feeling is to use two pointers from the front and back
    Then a few seconds of thought has me dismissing that option
    A while later I'm revisiting the option but then dismissing it again after trying a mental exercise
    Leaning towards starting with both pointers at the front and seeing where it goes.
    Having thoughts on using odd match and even match booleans to help visualize the process.
    Strongly reconsidering front and back being the right way after trying a front front mental exercise.
    I'm having a strong suspicion that both options are less than ideal.
    Looked at some concept tips and starting from the center seems to be right. Will explore this method.
     */
    public String longestPalindrome(String s) {
        StringBuilder result = new StringBuilder();
        boolean palindrome = false;
        boolean match = false;
        int counter = 0;

        int end = s.length() - 1;
        int maxLength = 0;

        for (int i = 0; i < end; i++) {

        }
        return result.toString();
    }

    public int centerCheck(String s, int left, int right) {
        return 0;
    }
}
