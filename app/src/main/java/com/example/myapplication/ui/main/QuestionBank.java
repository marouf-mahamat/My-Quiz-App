
package com.example.myapplication.ui.main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class QuestionBank {

    // Ordre : question, BONNE réponse, mauvaise réponse 1, mauvaise réponse 2
    private static final String[][] DATA = {

            {"Quelle est la capitale du Cameroun ?", "Yaoundé", "Douala", "Garoua"},
            {"Quelle est la capitale économique du Cameroun ?", "Douala", "Bafoussam", "Bamenda"},
            {"Quel est le plus haut sommet du Cameroun ?", "Mont Cameroun", "Mont Oku", "Mont Manengouba"},
            {"En quelle année le Cameroun francophone est-il devenu indépendant ?", "1960", "1958", "1972"},
            {"Quelle monnaie utilise le Cameroun ?", "Franc CFA", "Naira", "Cedi"},
            {"Quel est le plus long fleuve d'Afrique ?", "Le Nil", "Le Congo", "Le Niger"},
            {"Quel est le plus grand désert chaud ?", "Sahara", "Kalahari", "Gobi"},
            {"Quel est le plus grand océan ?", "Pacifique", "Atlantique", "Indien"},
            {"Quel est le plus grand pays du monde ?", "Russie", "Canada", "Chine"},
            {"Quelle est la capitale du Japon ?", "Tokyo", "Kyoto", "Osaka"},
            {"Quelle est la capitale de l'Australie ?", "Canberra", "Sydney", "Melbourne"},
            {"Quelle est la capitale du Canada ?", "Ottawa", "Toronto", "Montréal"},
            {"Quelle langue parle-t-on principalement au Brésil ?", "Portugais", "Espagnol", "Français"},
            {"Quelle planète est surnommée la planète rouge ?", "Mars", "Jupiter", "Vénus"},
            {"Quelle est la formule chimique de l'eau ?", "H2O", "CO2", "O2"},
            {"Quel est le symbole chimique de l'or ?", "Au", "Ag", "Or"},
            {"Quel organe pompe le sang ?", "Le cœur", "Le foie", "Le poumon"},
            {"Quel gaz les plantes absorbent-elles pour la photosynthèse ?", "Dioxyde de carbone", "Azote", "Hydrogène"},
            {"Combien d'os compte en général un adulte ?", "206", "106", "306"},
            {"À quelle température l'eau bout-elle au niveau de la mer ?", "100 °C", "90 °C", "120 °C"},
            {"Combien font 7 x 8 ?", "56", "54", "63"},
            {"Combien de côtés a un hexagone ?", "6", "5", "8"},
            {"Combien de jours compte une année bissextile ?", "366", "365", "364"},
            {"Qui a peint La Joconde ?", "Léonard de Vinci", "Picasso", "Michel-Ange"},
            {"Qui a écrit Les Misérables ?", "Victor Hugo", "Émile Zola", "Molière"},
            {"Qui a écrit Roméo et Juliette ?", "Shakespeare", "Voltaire", "Dante"},
            {"En quelle année s'est terminée la Seconde Guerre mondiale ?", "1945", "1918", "1939"},
            {"Qui a marché le premier sur la Lune ?", "Neil Armstrong", "Youri Gagarine", "Buzz Aldrin"},
            {"Combien de joueurs une équipe de football aligne-t-elle ?", "11", "9", "13"},
            {"Qui a gagné la Coupe du monde de football 2022 ?", "Argentine", "France", "Brésil"}
    };

    // Tirer un nombre de questions au hasard
    static Question[] draw(int count, long seed) {

        Random random = new Random(seed);

        // Copier les questions dans une liste
        List<String[]> rows = new ArrayList<>(Arrays.asList(DATA));

        // Mélanger les questions
        Collections.shuffle(rows, random);

        List<Question> picked = new ArrayList<>();

        // Vérifier le nombre de questions disponibles
        int total = Math.min(count, rows.size());

        for (int i = 0; i < total; i++) {

            String[] row = rows.get(i);

            // Récupérer la bonne réponse
            String good = row[1];

            // Préparer les trois réponses
            List<String> answers = new ArrayList<>(
                    Arrays.asList(good, row[2], row[3])
            );

            // Mélanger les réponses
            Collections.shuffle(answers, random);

            // Créer la question
            picked.add(new Question(
                    row[0],
                    answers.indexOf(good),
                    answers.toArray(new String[0])
            ));
        }

        // Retourner les questions sélectionnées
        return picked.toArray(new Question[0]);
    }
}
