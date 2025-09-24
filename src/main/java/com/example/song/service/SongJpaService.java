package com.example.song.service;

import com.example.song.model.Song;
import com.example.song.repository.SongJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class SongJpaService {

    @Autowired
    private SongJpaRepository songRepository;

    public ArrayList<Song> getSongs() {
        return new  ArrayList<>(songRepository.findAll());
    }

    public Song getsongById(int songId){
        try{
            Song song=songRepository.findById(songId).get();
            return song;
        }

        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
      public Song addSong(Song song){
        songRepository.save(song);
        return song;
      }
    public Song updateSong(int songId,Song song ){
         try{
            Song newSong=songRepository.findById(songId).get();
            if(song.getSongName()!=null){
                newSong.setSongName(song.getSongName());
            }
            if(song.getLyricist()!=null){
                newSong.setLyricist(song.getLyricist());
            }
            if(song.getMusicDirector()!=null){
                newSong.setMusicDirector(song.getMusicDirector());
            }
            songRepository.save(newSong);
            return newSong;
        }

        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    public void deleteSong(int songId){
         try{
            Song song=songRepository.findById(songId).get();
           songRepository.delete(song);
        }

        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}
