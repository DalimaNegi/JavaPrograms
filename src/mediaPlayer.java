interface mediaPlayer {
     void play();
     void pause();
     void stop();
}

class audioPlayer implements mediaPlayer{
    @Override
    public void play() {
        System.out.println("Audio is playing....");
    }
    public void pause() {
        System.out.println("Audio is paused....");
    }
    public void stop() {
        System.out.println("Audio is stopped....");
    }
}
class videoPlayer implements mediaPlayer{
    @Override
    public void play() {
        System.out.println("Video is playing....");
    }
    public void pause() {
        System.out.println("Video is paused....");
    }
    public void stop() {
        System.out.println("Video is stopped....");
    }
}

class test{
    public static void main(String[] args) {
        audioPlayer ap = new audioPlayer();
        ap.play();
        ap.pause();
        ap.stop();

        videoPlayer vp = new videoPlayer();
        vp.play();
        vp.pause();
        vp.stop();
    }
}
