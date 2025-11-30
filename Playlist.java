public class Playlist {
    private Song head;

    public void addsong(String title) {
        Song newSong = new Song(title);
        if (head == null) {
            head =  newSong;
        }else{
            Song temp = head;
            while (temp.next != null){
                temp =  temp.next;
            }
            temp.next = newSong;
        }
    }

    public void displayPlaylist() {
        Song temp = head;
        if (temp == null) {
            System.out.println("Playlist masih kosong");
            return;
        }

        System.out.println("My Playlist :");
        while (temp != null) {
            System.out.println("- " + temp.title);
            temp = temp.next;
        }
    }
}
    

