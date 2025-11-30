public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();

        playlist.addsong("Backburner");
        playlist.addsong("Autumn");
        playlist.addsong("So High School");
        playlist.addsong("Exile");
        playlist.addsong("Lowkey");

        playlist.displayPlaylist();
    }
}
