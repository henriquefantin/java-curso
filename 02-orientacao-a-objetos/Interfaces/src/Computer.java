public class Computer implements MusicPlayer, VideoPlayer {
    @Override
    public void playMusic() {
        System.out.println("Play music - PC");
    }

    @Override
    public void pauseMusic() {
        System.out.println("Pause music - PC");
    }

    @Override
    public void stopMusic() {
        System.out.println("Stop music - PC");
    }

    @Override
    public void playVideo() {
        System.out.println("Play video - PC");
    }

    @Override
    public void pauseVideo() {
        System.out.println("Pause video - PC");
    }

    @Override
    public void stopVideo() {
        System.out.println("Stop video - PC");
    }
}
