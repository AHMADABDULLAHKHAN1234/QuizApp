package com.example.quizapp;

import java.util.ArrayList;
import java.util.List;

public class QuizData {

    public static List<Question> getQuestions(String category) {
        List<Question> questions = new ArrayList<>();

        switch (category) {
            case "History":
                questions.add(new Question("Who was the first President of the United States?",
                        new String[]{"Abraham Lincoln", "George Washington", "Thomas Jefferson", "John Adams"}, 1));
                questions.add(new Question("In which year did World War II end?",
                        new String[]{"1943", "1944", "1945", "1946"}, 2));
                questions.add(new Question("Which empire was ruled by Julius Caesar?",
                        new String[]{"Greek", "Ottoman", "Roman", "Persian"}, 2));
                questions.add(new Question("The Berlin Wall fell in which year?",
                        new String[]{"1987", "1988", "1989", "1991"}, 2));
                questions.add(new Question("Who discovered America in 1492?",
                        new String[]{"Vasco da Gama", "Ferdinand Magellan", "Christopher Columbus", "Amerigo Vespucci"}, 2));
                break;

            case "Science":
                questions.add(new Question("What is the chemical symbol for water?",
                        new String[]{"WA", "H2O", "HO", "W2O"}, 1));
                questions.add(new Question("How many planets are in our Solar System?",
                        new String[]{"7", "8", "9", "10"}, 1));
                questions.add(new Question("What gas do plants absorb from the atmosphere?",
                        new String[]{"Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"}, 2));
                questions.add(new Question("What is the powerhouse of the cell?",
                        new String[]{"Nucleus", "Ribosome", "Mitochondria", "Golgi Apparatus"}, 2));
                questions.add(new Question("Which element has the symbol Au?",
                        new String[]{"Silver", "Copper", "Gold", "Aluminum"}, 2));
                break;

            case "Sports":
                questions.add(new Question("How many players are on a soccer team on the field?",
                        new String[]{"9", "10", "11", "12"}, 2));
                questions.add(new Question("How many rings are on the Olympic flag?",
                        new String[]{"4", "5", "6", "7"}, 1));
                questions.add(new Question("In tennis, what is a score of zero called?",
                        new String[]{"Nil", "Zero", "Love", "Blank"}, 2));
                questions.add(new Question("How many points is a touchdown in American football?",
                        new String[]{"4", "6", "7", "3"}, 1));
                questions.add(new Question("Which country has won the most FIFA World Cups?",
                        new String[]{"Germany", "Italy", "Argentina", "Brazil"}, 3));
                break;

            case "Music":
                questions.add(new Question("How many strings does a standard guitar have?",
                        new String[]{"4", "5", "6", "7"}, 2));
                questions.add(new Question("What does forte mean in music?",
                        new String[]{"Soft", "Loud", "Fast", "Slow"}, 1));
                questions.add(new Question("Who composed Symphony No. 5?",
                        new String[]{"Mozart", "Bach", "Beethoven", "Chopin"}, 2));
                questions.add(new Question("How many strings does a violin have?",
                        new String[]{"3", "4", "5", "6"}, 1));
                questions.add(new Question("What does BPM stand for in music?",
                        new String[]{"Beats Per Minute", "Bass Per Measure", "Bars Per Melody", "Beat Pitch Mode"}, 0));
                break;
        }
        return questions;
    }

    public static String[] getCategories() {
        return new String[]{"History", "Science", "Sports", "Music"};
    }
}