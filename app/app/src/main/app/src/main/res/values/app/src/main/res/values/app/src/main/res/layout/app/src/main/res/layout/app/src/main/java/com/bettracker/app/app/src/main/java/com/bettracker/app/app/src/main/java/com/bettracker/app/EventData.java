package com.bettracker.app;

import java.util.ArrayList;
import java.util.List;

public class EventData {

    public static List<Event> getFootballEvents() {
        List<Event> events = new ArrayList<>();
        events.add(new Event("Английская Премьер-Лига", "Сегодня 20:00", "Арсенал", "Челси", 1.85, 3.40, 2.10, "football"));
        events.add(new Event("Ла Лига", "Сегодня 21:00", "Реал Мадрид", "Барселона", 2.20, 3.50, 1.95, "football"));
        events.add(new Event("Серия A", "Завтра 18:00", "Ювентус", "Милан", 1.70, 3.60, 2.40, "football"));
        events.add(new Event("Бундеслига", "Завтра 19:30", "Бавария", "Дортмунд", 1.50, 4.20, 3.10, "football"));
        events.add(new Event("Лига Чемпионов", "Ср 22:00", "ПСЖ", "Ливерпуль", 2.00, 3.30, 2.05, "football"));
        events.add(new Event("РПЛ", "Сб 16:00", "Зенит", "Спартак", 1.60, 3.80, 2.80, "football"));
        return events;
    }

    public static List<Event> getBasketballEvents() {
        List<Event> events = new ArrayList<>();
        events.add(new Event("НБА", "Завтра 03:00", "Лейкерс", "Уорриорз", 1.90, 0, 1.90, "basketball"));
        events.add(new Event("НБА", "Завтра 04:00", "Селтикс", "Букс", 1.75, 0, 2.05, "basketball"));
        events.add(new Event("Евролига", "Завтра 21:00", "Реал", "Панатинаикос", 1.55, 0, 2.40, "basketball"));
        events.add(new Event("НБА", "Вс 02:30", "Бucks", "Хит", 2.10, 0, 1.70, "basketball"));
        return events;
    }

    public static List<Event> getTennisEvents() {
        List<Event> events = new ArrayList<>();
        events.add(new Event("US Open", "Сегодня 22:00", "Джокович", "Алькарас", 1.65, 0, 2.20, "tennis"));
        events.add(new Event("US Open", "Завтра 20:00", "Синнер", "Медведев", 1.45, 0, 2.70, "tennis"));
        events.add(new Event("ATP 1000", "Завтра 18:00", "Надалль", "Ципас", 1.80, 0, 2.00, "tennis"));
        return events;
    }

    public static List<Event> getHockeyEvents() {
        List<Event> events = new ArrayList<>();
        events.add(new Event("НХЛ", "Завтра 03:00", "Рейнджерс", "Бруинс", 1.70, 3.80, 2.30, "hockey"));
        events.add(new Event("КХЛ", "Сегодня 19:00", "ЦСКА", "СКА", 1.90, 4.00, 2.10, "hockey"));
        events.add(new Event("НХЛ", "Завтра 04:00", "Ойлерз", "Кэнекс", 2.00, 3.90, 1.85, "hockey"));
        return events;
    }

    public static List<Event> getMMAEvents() {
        List<Event> events = new ArrayList<>();
        events.add(new Event("UFC 300", "Вс 04:00", "Махачев", "Порье", 1.55, 0, 2.45, "mma"));
        events.add(new Event("UFC 300", "Вс 05:00", "Адесания", "Туива", 2.10, 0, 1.70, "mma"));
        events.add(new Event("ONE Championship", "Сб 17:00", "Родсанай", "Джонс", 1.80, 0, 2.00, "mma"));
        return events;
    }

    public static List<Event> getEsportsEvents() {
        List<Event> events = new ArrayList<>();
        events.add(new Event("The International", "Сегодня 15:00", "Team Spirit", "LGD Gaming", 1.75, 0, 2.05, "esports"));
        events.add(new Event("IEM Katowice", "Завтра 14:00", "NaVi", "G2 Esports", 1.90, 0, 1.90, "esports"));
        events.add(new Event("LEC Summer", "Завтра 18:00", "G2", "Fnatic", 2.10, 0, 1.70, "esports"));
        return events;
    }
}
