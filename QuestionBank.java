// ─────────────────────────────────────────────
//  QuestionBank.java  — All questions by category
// ─────────────────────────────────────────────

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuestionBank {

    // Returns questions filtered by category ("all", "science", "history", etc.)
    public static List<Question> getQuestions(String category) {
        List<Question> all = new ArrayList<>();
        all.addAll(getScienceQuestions());
        all.addAll(getHistoryQuestions());
        all.addAll(getGeographyQuestions());
        all.addAll(getTechQuestions());
        all.addAll(getMathQuestions());

        if (category.equalsIgnoreCase("all")) {
            Collections.shuffle(all);
            return all.subList(0, Math.min(10, all.size()));
        }

        List<Question> filtered = new ArrayList<>();
        for (Question q : all) {
            if (q.getCategory().equalsIgnoreCase(category)) {
                filtered.add(q);
            }
        }
        Collections.shuffle(filtered);
        return filtered.subList(0, Math.min(10, filtered.size()));
    }

    // ── SCIENCE ──
    private static List<Question> getScienceQuestions() {
        List<Question> list = new ArrayList<>();

        list.add(new Question(
            "What is the powerhouse of the cell?",
            new String[]{"Nucleus", "Mitochondria", "Ribosome", "Vacuole"},
            1, "Science",
            "Mitochondria produce ATP, the cell's energy currency."
        ));
        list.add(new Question(
            "What is the chemical symbol for Gold?",
            new String[]{"Go", "Gd", "Au", "Ag"},
            2, "Science",
            "Au comes from the Latin word 'Aurum'."
        ));
        list.add(new Question(
            "How many bones are in the adult human body?",
            new String[]{"186", "206", "256", "306"},
            1, "Science",
            "Adults have 206 bones; babies are born with around 270."
        ));
        list.add(new Question(
            "What gas do plants absorb during photosynthesis?",
            new String[]{"Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"},
            2, "Science",
            "Plants absorb CO2 and release O2 during photosynthesis."
        ));
        list.add(new Question(
            "What is the speed of light (approx)?",
            new String[]{"150,000 km/s", "500,000 km/s", "300,000 km/s", "100,000 km/s"},
            2, "Science",
            "Light travels at ~299,792 km/s in a vacuum."
        ));
        list.add(new Question(
            "What element has atomic number 1?",
            new String[]{"Helium", "Carbon", "Hydrogen", "Oxygen"},
            2, "Science",
            "Hydrogen is the lightest and most abundant element."
        ));
        list.add(new Question(
            "What is the hardest natural substance on Earth?",
            new String[]{"Iron", "Quartz", "Obsidian", "Diamond"},
            3, "Science",
            "Diamond rates 10 on the Mohs hardness scale."
        ));
        list.add(new Question(
            "Which organ produces insulin?",
            new String[]{"Liver", "Kidney", "Spleen", "Pancreas"},
            3, "Science",
            "The pancreas produces insulin to regulate blood sugar."
        ));
        list.add(new Question(
            "What planet is known as the Red Planet?",
            new String[]{"Venus", "Jupiter", "Mars", "Saturn"},
            2, "Science",
            "Mars gets its reddish colour from iron oxide on its surface."
        ));
        list.add(new Question(
            "What force keeps planets in orbit around the Sun?",
            new String[]{"Magnetism", "Friction", "Inertia", "Gravity"},
            3, "Science",
            "Gravity is the attractive force between masses."
        ));

        return list;
    }

    // ── HISTORY ──
    private static List<Question> getHistoryQuestions() {
        List<Question> list = new ArrayList<>();

        list.add(new Question(
            "In which year did World War II end?",
            new String[]{"1943", "1944", "1946", "1945"},
            3, "History",
            "WWII ended in 1945 — Germany in May, Japan in September."
        ));
        list.add(new Question(
            "Who was the first President of the United States?",
            new String[]{"Abraham Lincoln", "Thomas Jefferson", "George Washington", "John Adams"},
            2, "History",
            "George Washington served from 1789 to 1797."
        ));
        list.add(new Question(
            "Which empire was ruled by Julius Caesar?",
            new String[]{"Greek", "Ottoman", "Roman", "Egyptian"},
            2, "History",
            "Julius Caesar was a Roman general and statesman."
        ));
        list.add(new Question(
            "Who invented the telephone?",
            new String[]{"Nikola Tesla", "Thomas Edison", "Alexander Graham Bell", "Guglielmo Marconi"},
            2, "History",
            "Alexander Graham Bell invented the telephone in 1876."
        ));
        list.add(new Question(
            "The French Revolution began in which year?",
            new String[]{"1776", "1789", "1804", "1815"},
            1, "History",
            "The French Revolution started in 1789 with the storming of the Bastille."
        ));
        list.add(new Question(
            "Which country was the first to land on the Moon?",
            new String[]{"USSR", "China", "UK", "USA"},
            3, "History",
            "NASA's Apollo 11 landed Neil Armstrong on the Moon on July 20, 1969."
        ));
        list.add(new Question(
            "The Renaissance began in which country?",
            new String[]{"France", "Spain", "Germany", "Italy"},
            3, "History",
            "The Renaissance originated in Italy in the 14th-17th centuries."
        ));
        list.add(new Question(
            "Which war ended with the Treaty of Versailles?",
            new String[]{"WWII", "Korean War", "WWI", "Vietnam War"},
            2, "History",
            "WWI officially ended with the Treaty of Versailles in 1919."
        ));
        list.add(new Question(
            "The Great Wall of China was primarily built to protect against which group?",
            new String[]{"Romans", "Mongols", "Persians", "Huns"},
            1, "History",
            "The wall defended against Mongol invasions from the north."
        ));
        list.add(new Question(
            "What ancient wonder was located in Alexandria?",
            new String[]{"Colossus", "Hanging Gardens", "Great Lighthouse", "Pyramids"},
            2, "History",
            "The Lighthouse of Alexandria was one of the Seven Wonders of the Ancient World."
        ));

        return list;
    }

    // ── GEOGRAPHY ──
    private static List<Question> getGeographyQuestions() {
        List<Question> list = new ArrayList<>();

        list.add(new Question(
            "What is the longest river in the world?",
            new String[]{"Amazon", "Congo", "Yangtze", "Nile"},
            3, "Geography",
            "The Nile River in Africa stretches ~6,650 km."
        ));
        list.add(new Question(
            "What is the smallest country in the world?",
            new String[]{"Monaco", "San Marino", "Liechtenstein", "Vatican City"},
            3, "Geography",
            "Vatican City at 0.44 km2 is the world's smallest country."
        ));
        list.add(new Question(
            "Mount Everest is in which mountain range?",
            new String[]{"Andes", "Alps", "Rockies", "Himalayas"},
            3, "Geography",
            "Everest is in the Himalayas on the Nepal-Tibet border."
        ));
        list.add(new Question(
            "What is the capital of Australia?",
            new String[]{"Sydney", "Melbourne", "Brisbane", "Canberra"},
            3, "Geography",
            "Canberra has been Australia's capital since 1913."
        ));
        list.add(new Question(
            "Which ocean is the largest?",
            new String[]{"Atlantic", "Indian", "Arctic", "Pacific"},
            3, "Geography",
            "The Pacific Ocean covers over 30% of Earth's surface."
        ));
        list.add(new Question(
            "Which country has the longest coastline?",
            new String[]{"Australia", "Russia", "Norway", "Canada"},
            3, "Geography",
            "Canada's coastline is ~202,080 km long."
        ));
        list.add(new Question(
            "The Amazon Rainforest is primarily in which country?",
            new String[]{"Colombia", "Peru", "Venezuela", "Brazil"},
            3, "Geography",
            "About 60% of the Amazon Rainforest is in Brazil."
        ));
        list.add(new Question(
            "Which desert is the largest in the world?",
            new String[]{"Gobi", "Sahara", "Arabian", "Antarctic"},
            3, "Geography",
            "Antarctica is the largest desert at ~14.2 million km2."
        ));
        list.add(new Question(
            "Which country has the most natural lakes?",
            new String[]{"USA", "Russia", "Finland", "Canada"},
            3, "Geography",
            "Canada has over 2 million natural lakes."
        ));
        list.add(new Question(
            "The Sahara Desert is on which continent?",
            new String[]{"Asia", "South America", "Australia", "Africa"},
            3, "Geography",
            "The Sahara is the world's largest hot desert, spanning northern Africa."
        ));

        return list;
    }

    // ── TECHNOLOGY ──
    private static List<Question> getTechQuestions() {
        List<Question> list = new ArrayList<>();

        list.add(new Question(
            "What does 'CPU' stand for?",
            new String[]{"Computer Processing Unit", "Central Processing Unit", "Control Power Unit", "Core Program Unit"},
            1, "Technology",
            "CPU - Central Processing Unit - is the brain of a computer."
        ));
        list.add(new Question(
            "Who co-founded Apple Inc.?",
            new String[]{"Bill Gates", "Elon Musk", "Steve Jobs", "Mark Zuckerberg"},
            2, "Technology",
            "Steve Jobs co-founded Apple in 1976 with Steve Wozniak and Ronald Wayne."
        ));
        list.add(new Question(
            "What does 'HTML' stand for?",
            new String[]{"High Text Making Language", "Hyper Text Markup Language", "Hyper Transfer Markup Logic", "High Transfer Markup Language"},
            1, "Technology",
            "HTML defines the structure of web pages."
        ));
        list.add(new Question(
            "Which company created Java?",
            new String[]{"Microsoft", "IBM", "Google", "Sun Microsystems"},
            3, "Technology",
            "Java was created by Sun Microsystems in 1995."
        ));
        list.add(new Question(
            "What is the binary equivalent of decimal 10?",
            new String[]{"1100", "1001", "1011", "1010"},
            3, "Technology",
            "10 in binary: 8+2 = 1010."
        ));
        list.add(new Question(
            "What does 'RAM' stand for?",
            new String[]{"Random Access Memory", "Read Access Memory", "Rapid Array Module", "Run-time Allotted Memory"},
            0, "Technology",
            "RAM provides fast temporary storage for active programs."
        ));
        list.add(new Question(
            "Which company developed the Android OS?",
            new String[]{"Apple", "Microsoft", "Google", "Samsung"},
            2, "Technology",
            "Google acquired Android Inc. in 2005 and launched Android in 2008."
        ));
        list.add(new Question(
            "What does 'URL' stand for?",
            new String[]{"Uniform Resource Locator", "Universal Resource Link", "Unified Routing Language", "Uniform Routing Locator"},
            0, "Technology",
            "URL stands for Uniform Resource Locator - a web address."
        ));
        list.add(new Question(
            "Which language is known as the 'language of the web'?",
            new String[]{"Python", "Java", "C++", "JavaScript"},
            3, "Technology",
            "JavaScript runs natively in browsers and powers web interactivity."
        ));
        list.add(new Question(
            "What does 'OOP' stand for in programming?",
            new String[]{"Open Object Processing", "Object Oriented Programming", "Ordered Output Protocol", "Online Object Platform"},
            1, "Technology",
            "OOP - Object Oriented Programming - uses objects and classes."
        ));

        return list;
    }

    // ── MATH ──
    private static List<Question> getMathQuestions() {
        List<Question> list = new ArrayList<>();

        list.add(new Question(
            "What is the value of pi to 2 decimal places?",
            new String[]{"3.12", "3.41", "3.16", "3.14"},
            3, "Math",
            "pi is approximately 3.14159..."
        ));
        list.add(new Question(
            "What is 12 x 13?",
            new String[]{"144", "148", "162", "156"},
            3, "Math",
            "12 x 13 = 120 + 36 = 156."
        ));
        list.add(new Question(
            "What is the square root of 144?",
            new String[]{"11", "13", "14", "12"},
            3, "Math",
            "12 x 12 = 144, so root(144) = 12."
        ));
        list.add(new Question(
            "How many sides does a heptagon have?",
            new String[]{"5", "6", "8", "7"},
            3, "Math",
            "A heptagon has 7 sides. Hepta = 7 in Greek."
        ));
        list.add(new Question(
            "What is 20% of 250?",
            new String[]{"40", "45", "55", "50"},
            3, "Math",
            "20% of 250 = 0.20 x 250 = 50."
        ));
        list.add(new Question(
            "What is the next prime number after 11?",
            new String[]{"12", "14", "15", "13"},
            3, "Math",
            "13 is prime - only divisible by 1 and 13."
        ));
        list.add(new Question(
            "A triangle has angles 60 and 80 degrees. What is the third?",
            new String[]{"30", "50", "60", "40"},
            3, "Math",
            "180 - 60 - 80 = 40. Angles in a triangle sum to 180."
        ));
        list.add(new Question(
            "What is 2 to the power of 8?",
            new String[]{"128", "64", "512", "256"},
            3, "Math",
            "2^8 = 256."
        ));
        list.add(new Question(
            "The Fibonacci sequence: 0,1,1,2,3,5 - what comes next?",
            new String[]{"7", "9", "6", "8"},
            3, "Math",
            "5 + 3 = 8. Each number is the sum of the two before it."
        ));
        list.add(new Question(
            "What is the area of a circle with radius 7? (pi = 3.14)",
            new String[]{"43.98", "49", "21.98", "153.86"},
            3, "Math",
            "Area = pi * r^2 = 3.14 * 49 = 153.86."
        ));

        return list;
    }
}
