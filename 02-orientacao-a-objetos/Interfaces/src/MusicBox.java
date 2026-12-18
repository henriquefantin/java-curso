public class MusicBox implements MusicPlayer {
    @Override
    public void playMusic() {
        System.out.println("Play music - MusicBox");
    }

    @Override
    public void pauseMusic() {
        System.out.println("Pause music - MusicBox");
    }

    @Override
    public void stopMusic() {
        System.out.println("Stop music - MusicBox");
    }

}
