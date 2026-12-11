package com.ridehailing.service;
import com.ridehailing.model.user.Captain;import java.util.*;
public final class RatingService {public List<Captain> leaderboard(List<Captain> cs){return cs.stream().sorted(Comparator.comparingDouble(Captain::getAverageRating).reversed().thenComparing(Comparator.comparingInt(Captain::ratingCount).reversed())).toList();}public List<Captain> flaggedCaptains(List<Captain> cs){return cs.stream().filter(c->c.ratingCount()>=5&&c.getAverageRating()<4).toList();}}
