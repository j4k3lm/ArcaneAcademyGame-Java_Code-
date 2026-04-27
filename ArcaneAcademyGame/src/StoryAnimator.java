public class StoryAnimator {

    public static void animate(String text) {
        animate(text, 20);
    }

    public static void animate(String text, int speed) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            try { Thread.sleep(speed); } catch (Exception e) {}
        }
        System.out.println();
    }
}

