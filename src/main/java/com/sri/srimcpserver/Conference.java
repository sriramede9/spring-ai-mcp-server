package com.sri.srimcpserver;

import java.util.List;

public record Conference(String name, int year, String[] dates, String location,String[] tracks,String[] rooms, List<Session> sessions) {
}
