package org.launchcode.staywell.config;

import org.launchcode.staywell.models.Suggestion;
import org.launchcode.staywell.models.WellnessGoal;
import org.launchcode.staywell.repositories.SuggestionRepository;
import org.launchcode.staywell.repositories.WellnessGoalRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Order(2)
public class SuggestionDataLoader implements CommandLineRunner {

    private final SuggestionRepository suggestionRepository;
    private final WellnessGoalRepository wellnessGoalRepository;

    public SuggestionDataLoader(
            SuggestionRepository suggestionRepository,
            WellnessGoalRepository wellnessGoalRepository) {
        this.suggestionRepository = suggestionRepository;
        this.wellnessGoalRepository = wellnessGoalRepository;
    }

    @Override
    public void run(String... args) {

        if (suggestionRepository.count() == 0) {

            List<Suggestion> suggestions = new ArrayList<>();

            addBoostEnergySuggestions(suggestions);
            addSleepBetterSuggestions(suggestions);
            addReduceStressSuggestions(suggestions);
            addBuildStrengthSuggestions(suggestions);
            addImproveDigestionSuggestions(suggestions);

            suggestionRepository.saveAll(suggestions);
        }
    }

    private void addBoostEnergySuggestions(List<Suggestion> suggestions) {

        WellnessGoal goal = getGoal("Boost Energy");

        // Healthy habits
        suggestions.add(habit(goal, "Get outside for morning light soon after waking"));
        suggestions.add(habit(goal, "Pair carbohydrates with protein or healthy fat for steadier energy"));
        suggestions.add(habit(goal, "Take a short walk during your usual afternoon energy drop"));

        // 5-minute plan
        suggestions.add(activity(goal, "Step outside for a few minutes of natural light", 5));
        suggestions.add(activity(goal, "Drink a glass of water", 5));

        // 15-minute plan
        suggestions.add(activity(goal, "Take a 10-minute walk outside", 15));
        suggestions.add(activity(goal, "Prepare a snack with protein and carbohydrates", 15));
        suggestions.add(activity(goal, "Refill your water bottle", 15));

        // 30-minute plan
        suggestions.add(activity(goal, "Take a 15-minute outdoor walk", 30));
        suggestions.add(activity(goal, "Prepare a balanced meal with protein and fiber", 30));
        suggestions.add(activity(goal, "Prepare tomorrow's breakfast or snack", 30));

        // Supplements
        suggestions.add(supplement(goal, "Vitamin B12",
                "Supports normal energy metabolism",
                "Common food sources include eggs, dairy, fish, and fortified foods"));

        suggestions.add(supplement(goal, "Iron",
                "Helps your body transport oxygen",
                "Iron supplements are best used when there is a real need or deficiency"));

        suggestions.add(supplement(goal, "CoQ10",
                "Plays a role in cellular energy production",
                "CoQ10 has been studied for its possible effect on fatigue"));
    }

    private void addSleepBetterSuggestions(List<Suggestion> suggestions) {

        WellnessGoal goal = getGoal("Sleep Better");

        // Healthy habits
        suggestions.add(habit(goal, "Get morning daylight to support your sleep-wake schedule"));
        suggestions.add(habit(goal, "Keep your wake-up time consistent, even after a late night"));
        suggestions.add(habit(goal, "Lower lights and screen brightness before bedtime"));

        // 5-minute plan
        suggestions.add(activity(goal, "Dim the lights around you", 5));
        suggestions.add(activity(goal, "Set your phone to night mode", 5));

        // 15-minute plan
        suggestions.add(activity(goal, "Put your phone away", 15));
        suggestions.add(activity(goal, "Do a few minutes of gentle stretching", 15));
        suggestions.add(activity(goal, "Prepare your bedroom for sleep", 15));

        // 30-minute plan
        suggestions.add(activity(goal, "Take a warm shower", 30));
        suggestions.add(activity(goal, "Spend 10 minutes doing a quiet activity", 30));
        suggestions.add(activity(goal, "Prepare for a consistent wake-up time tomorrow", 30));

        // Supplements
        suggestions.add(supplement(goal, "Magnesium",
                "Supports normal muscle and nerve function",
                "Food sources include nuts, seeds, beans, and leafy greens"));

        suggestions.add(supplement(goal, "Melatonin",
                "Helps regulate the sleep-wake cycle",
                "It is usually used for timing sleep rather than as a general sleep solution"));

        suggestions.add(supplement(goal, "Glycine",
                "An amino acid that may support sleep quality",
                "Glycine is naturally produced by the body and is also found in protein-rich foods"));
    }

    private void addReduceStressSuggestions(List<Suggestion> suggestions) {

        WellnessGoal goal = getGoal("Reduce Stress");

        // Healthy habits
        suggestions.add(habit(goal, "Try a longer exhale when you feel tense"));
        suggestions.add(habit(goal, "Write tomorrow's tasks down before ending your day"));
        suggestions.add(habit(goal, "Create one short phone-free period each day"));

        // 5-minute plan
        suggestions.add(activity(goal, "Take five slow breaths with longer exhales", 5));
        suggestions.add(activity(goal, "Write down the main thing on your mind", 5));

        // 15-minute plan
        suggestions.add(activity(goal, "Take a 10-minute phone-free walk", 15));
        suggestions.add(activity(goal, "Practice slow breathing for a few minutes", 15));
        suggestions.add(activity(goal, "Write down your top priority for later", 15));

        // 30-minute plan
        suggestions.add(activity(goal, "Take a longer walk without your phone", 30));
        suggestions.add(activity(goal, "Do gentle stretching", 30));
        suggestions.add(activity(goal, "Write tomorrow's top three priorities", 30));

        // Supplements
        suggestions.add(supplement(goal, "Magnesium",
                "Supports normal nervous system function",
                "It is also naturally found in foods like nuts, seeds, beans, and greens"));

        suggestions.add(supplement(goal, "L-Theanine",
                "Often discussed for relaxation and calm focus",
                "It is naturally found in tea leaves"));

        suggestions.add(supplement(goal, "Ashwagandha",
                "An herb that has been studied for stress support",
                "It may interact with medications and is not appropriate for everyone"));
    }

    private void addBuildStrengthSuggestions(List<Suggestion> suggestions) {

        WellnessGoal goal = getGoal("Build Strength");

        // Healthy habits
        suggestions.add(habit(goal, "Spread protein across your meals instead of saving most of it for dinner"));
        suggestions.add(habit(goal, "Track one exercise so you can gradually increase reps or resistance"));
        suggestions.add(habit(goal, "Treat recovery days as part of your training"));

        // 5-minute plan
        suggestions.add(activity(goal, "Plan your next workout", 5));
        suggestions.add(activity(goal, "Prepare a protein-rich snack", 5));

        // 15-minute plan
        suggestions.add(activity(goal, "Complete a short strength circuit", 15));
        suggestions.add(activity(goal, "Write down your reps", 15));
        suggestions.add(activity(goal, "Prepare a recovery snack", 15));

        // 30-minute plan
        suggestions.add(activity(goal, "Complete a full-body strength workout", 30));
        suggestions.add(activity(goal, "Record your exercises and reps", 30));
        suggestions.add(activity(goal, "Prepare a balanced post-workout meal", 30));

        // Supplements
        suggestions.add(supplement(goal, "Creatine",
                "Supports strength and high-intensity exercise performance",
                "Creatine monohydrate is the most commonly studied form"));

        suggestions.add(supplement(goal, "Protein",
                "Helps support muscle repair and growth",
                "Protein supplements are mainly useful when food intake does not meet your needs"));

        suggestions.add(supplement(goal, "Beta-Alanine",
                "May support performance during high-intensity exercise",
                "It works by helping increase carnosine levels in muscle"));
    }

    private void addImproveDigestionSuggestions(List<Suggestion> suggestions) {

        WellnessGoal goal = getGoal("Improve Digestion");

        // Healthy habits
        suggestions.add(habit(goal, "Increase fiber gradually instead of adding a large amount at once"));
        suggestions.add(habit(goal, "Take a short walk after a meal"));
        suggestions.add(habit(goal, "Eat more slowly and give yourself time to notice fullness"));

        // 5-minute plan
        suggestions.add(activity(goal, "Take a short walk after your meal", 5));
        suggestions.add(activity(goal, "Drink some water", 5));

        // 15-minute plan
        suggestions.add(activity(goal, "Take a 10-minute walk after eating", 15));
        suggestions.add(activity(goal, "Choose a fiber-rich food for your next meal", 15));
        suggestions.add(activity(goal, "Eat your next snack without rushing", 15));

        // 30-minute plan
        suggestions.add(activity(goal, "Prepare a meal containing fiber, protein, and vegetables", 30));
        suggestions.add(activity(goal, "Take a walk after eating", 30));
        suggestions.add(activity(goal, "Write down one food or eating habit you want to observe", 30));

        // Supplements
        suggestions.add(supplement(goal, "Probiotics",
                "May support gut bacteria depending on the strain",
                "Different probiotic strains can have different effects"));

        suggestions.add(supplement(goal, "Fiber Supplement",
                "Can help increase daily fiber intake",
                "Increase fiber gradually and drink enough fluids"));

        suggestions.add(supplement(goal, "Peppermint Oil",
                "May help with some digestive symptoms",
                "Enteric-coated peppermint oil has been studied for IBS symptoms"));
    }

    private WellnessGoal getGoal(String name) {
        return wellnessGoalRepository.findByName(name)
                .orElseThrow(() ->
                        new IllegalStateException("Wellness goal not found: " + name));
    }

    private Suggestion habit(WellnessGoal goal, String title) {
        return new Suggestion(goal, title, null, "HABIT", null, null);
    }

    private Suggestion activity(WellnessGoal goal, String title, Integer duration) {
        return new Suggestion(goal, title, null, "ACTIVITY", duration, null);
    }

    private Suggestion supplement(WellnessGoal goal, String title,
                                  String description, String tip) {
        return new Suggestion(goal, title, description, "SUPPLEMENT", null, tip);
    }

}
