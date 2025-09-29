package exercise1.structural;

interface MediaPlayer { void play(String audioType, String fileName); }

class AudioPlayer implements MediaPlayer {
    public void play(String audioType, String fileName) {
        if(audioType.equalsIgnoreCase("mp3"))
            System.out.println("Playing mp3 file: " + fileName);
        else
            System.out.println("Invalid media. Using adapter...");
    }
}

interface AdvancedMediaPlayer { void playVlc(String fileName); void playMp4(String fileName); }

class VlcPlayer implements AdvancedMediaPlayer {
    public void playVlc(String fileName) { System.out.println("Playing vlc: " + fileName); }
    public void playMp4(String fileName) {}
}

class MediaAdapter implements MediaPlayer {
    AdvancedMediaPlayer advancedMusicPlayer;
    public MediaAdapter(String audioType) {
        if(audioType.equalsIgnoreCase("vlc")) advancedMusicPlayer = new VlcPlayer();
    }
    public void play(String audioType, String fileName) {
        if(audioType.equalsIgnoreCase("vlc")) advancedMusicPlayer.playVlc(fileName);
    }
}

class AdapterDemo {
    public static void runDemo() {
        AudioPlayer audioPlayer = new AudioPlayer();
        audioPlayer.play("mp3","song.mp3");
        MediaPlayer mp = new MediaAdapter("vlc");
        mp.play("vlc","movie.vlc");
    }
}
