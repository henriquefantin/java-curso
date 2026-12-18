public class Smartphone implements MusicPlayer, VideoPlayer {
    @Override
    public void playMusic() {
        System.out.println("Play music - Smartphone");
    }

    @Override
    public void pauseMusic() {
        System.out.println("Pause music - Smartphone");
    }

    @Override
    public void stopMusic() {
        System.out.println("Stop music - Smartphone");
    }

    @Override
    public void playVideo() {
        System.out.println("Play video - Smartphone");
    }

    @Override
    public void pauseVideo() {
        System.out.println("Pause video - Smartphone");
    }

    @Override
    public void stopVideo() {
        System.out.println("Stop video - Smartphone");
    }
}
