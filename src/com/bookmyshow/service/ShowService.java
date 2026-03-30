package com.bookmyshow.service;

import com.bookmyshow.enums.SeatStatus;
import com.bookmyshow.exception.ShowNotFoundException;
import com.bookmyshow.model.City;
import com.bookmyshow.model.Movie;
import com.bookmyshow.model.Screen;
import com.bookmyshow.model.Seat;
import com.bookmyshow.model.Show;
import com.bookmyshow.model.Theater;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ShowService {

    private List<Show> allShows;
    private List<Movie> allMovies;
    private List<Theater> allTheaters;

    public ShowService() {
        this.allShows = new ArrayList<>();
        this.allMovies = new ArrayList<>();
        this.allTheaters = new ArrayList<>();
    }

    public void addMovie(Movie movie) {
        allMovies.add(movie);
        System.out.println("Movie added: " + movie.getTitle() + ".");
    }

    public void addTheater(Theater theater) {
        allTheaters.add(theater);
        System.out.println("Theater added: " + theater.getName() + ".");
    }

    public Show scheduleShow(Movie movie, Screen screen, LocalDateTime startTime) {
        String showId = UUID.randomUUID().toString();
        Show show = new Show(showId, movie, screen, startTime);
        allShows.add(show);
        System.out.println("Show scheduled: " + movie.getTitle() + " at " + startTime + ".");
        return show;
    }

    public List<Show> getShowsForMovieInCity(Movie movie, City city) {
        List<Show> result = new ArrayList<>();
        for (int i = 0; i < allShows.size(); i++) {
            Show show = allShows.get(i);
            boolean movieMatches = show.getMovie().getId().equals(movie.getId());
            boolean cityMatches = show.getScreen().getTheater().getCity().getId().equals(city.getId());
            if (movieMatches && cityMatches) {
                result.add(show);
            }
        }
        return result;
    }

    public List<Seat> getAvailableSeatsForShow(Show show) {
        List<Seat> availableSeats = new ArrayList<>();
        List<Seat> allSeats = show.getScreen().getSeats();
        for (int i = 0; i < allSeats.size(); i++) {
            Seat seat = allSeats.get(i);
            if (show.getSeatStatus(seat.getId()) == SeatStatus.AVAILABLE) {
                availableSeats.add(seat);
            }
        }
        return availableSeats;
    }

    public Show findShowById(String id) {
        for (int i = 0; i < allShows.size(); i++) {
            Show show = allShows.get(i);
            if (show.getId().equals(id)) {
                return show;
            }
        }
        throw new ShowNotFoundException("Show with id " + id + " not found.");
    }
}
