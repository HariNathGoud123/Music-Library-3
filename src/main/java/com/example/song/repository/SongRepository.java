package com.example.song.repository;
import java.util.*;
import com.example.song.model.Song;   

public interface SongRepository{
    ArrayList<Song> getSongs();
    Song getsongById(int songId);
    Song updateSong(int songId,Song song);
    Song addSong(Song song);
    void deleteSong(int songId);
}