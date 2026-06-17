package com.example.ecoquest;

// Holds all the quiz questions for Hope Lemon, split up by topic.
// Before, QuizActivity only had one set of climate change questions
// no matter which topic the user picked. Now each topic (climate,
// deforestation, pollution, biodiversity, poverty, resources) has its
// own 10 questions.
public class QuizBank {

    // Simple holder for one quiz question. correctIndex is which option
    // (0, 1 or 2) is the right answer.
    public static class Question {
        String text;
        String[] options;
        int correctIndex;
        String explanation;

        Question(String text, String[] options, int correctIndex, String explanation) {
            this.text = text;
            this.options = options;
            this.correctIndex = correctIndex;
            this.explanation = explanation;
        }
    }

    public static Question[] getQuestions(String topic) {
        if (topic == null) {
            return climateQuestions;
        }

        switch (topic) {
            case "deforestation":
                return deforestationQuestions;
            case "pollution":
                return pollutionQuestions;
            case "biodiversity":
                return biodiversityQuestions;
            case "poverty":
                return povertyQuestions;
            case "resources":
                return resourcesQuestions;
            case "climate":
            default:
                // fall back to climate if the topic key wasn't recognised,
                // just so the quiz doesn't crash if something gets passed in wrong
                return climateQuestions;
        }
    }

    private static final Question[] climateQuestions = {
            new Question(
                    "What is the main driver of the climate change happening today?",
                    new String[]{"Changes in the sun's brightness", "Human activities such as burning fossil fuels", "Natural ocean cycles only"},
                    1,
                    "Scientists agree the rapid warming seen over the last century is mainly caused by human activity, especially burning fossil fuels."
            ),
            new Question(
                    "Which gas is most responsible for trapping heat and warming the planet?",
                    new String[]{"Carbon dioxide", "Oxygen", "Nitrogen"},
                    0,
                    "Carbon dioxide is the main greenhouse gas released by human activity and is responsible for most of the extra warming."
            ),
            new Question(
                    "Which of these activities releases the most CO2?",
                    new String[]{"Recycling paper", "Planting a garden", "Burning coal for electricity"},
                    2,
                    "Burning fossil fuels like coal for energy releases huge amounts of CO2 into the atmosphere."
            ),
            new Question(
                    "Which of these is a renewable energy source?",
                    new String[]{"Coal", "Solar power", "Oil"},
                    1,
                    "Solar power comes from the sun, which won't run out, making it renewable, unlike fossil fuels."
            ),
            new Question(
                    "What does the greenhouse effect actually do?",
                    new String[]{"Cools the planet down", "Blocks all sunlight", "Traps heat near the Earth's surface"},
                    2,
                    "The greenhouse effect traps heat in the atmosphere, which keeps Earth warm enough for life, but too much trapped heat causes extra warming."
            ),
            new Question(
                    "Which sector produces a large share of greenhouse gas emissions?",
                    new String[]{"Transportation", "Reading", "Sleeping"},
                    0,
                    "Cars, planes and ships burn large amounts of fuel, making transport a major source of emissions."
            ),
            new Question(
                    "What is one effect of rising global temperatures?",
                    new String[]{"Lower sea levels", "Rising sea levels", "Less extreme weather"},
                    1,
                    "Melting ice and warming oceans cause sea levels to rise, threatening coastal areas."
            ),
            new Question(
                    "Why are forests important when it comes to climate change?",
                    new String[]{"They release plastic", "They absorb carbon dioxide", "They create pollution"},
                    1,
                    "Trees absorb CO2 from the air, so forests help reduce the amount of greenhouse gas in the atmosphere."
            ),
            new Question(
                    "What is something an individual can do to help fight climate change?",
                    new String[]{"Use more energy", "Ignore the issue", "Use sustainable transport"},
                    2,
                    "Walking, cycling or using public transport produces fewer emissions than driving alone."
            ),
            new Question(
                    "What is the main goal of the Paris Agreement?",
                    new String[]{"Increase emissions worldwide", "Limit global warming", "Stop all industry completely"},
                    1,
                    "The Paris Agreement aims to keep global temperature rise well below 2°C compared to pre-industrial levels."
            )
    };

    private static final Question[] deforestationQuestions = {
            new Question(
                    "What does deforestation mean?",
                    new String[]{"Planting new forests", "Clearing or removing large areas of forest", "Protecting wildlife reserves"},
                    1,
                    "Deforestation is when large areas of forest are cut down or cleared, usually to make space for farming, roads or cities."
            ),
            new Question(
                    "What is the biggest cause of deforestation worldwide?",
                    new String[]{"Agriculture", "Stargazing", "Snow removal"},
                    0,
                    "Most deforestation happens because forest land is cleared to grow crops or raise livestock."
            ),
            new Question(
                    "Besides farming, what else causes forests to be cut down?",
                    new String[]{"Recycling programs", "Logging and mining", "Ocean cleanups"},
                    1,
                    "Logging, mining, road building and urban expansion all contribute to forests being cleared."
            ),
            new Question(
                    "How does deforestation affect biodiversity?",
                    new String[]{"It increases the number of species", "It has no effect", "Many animals and plants lose their habitats"},
                    2,
                    "When forests disappear, the animals and plants that live there lose their homes, which reduces biodiversity."
            ),
            new Question(
                    "Why does deforestation increase the amount of CO2 in the atmosphere?",
                    new String[]{"Trees produce CO2 when planted", "There are fewer trees left to absorb CO2", "Cutting trees releases oxygen only"},
                    1,
                    "Trees normally absorb CO2, so when there are fewer of them, more CO2 stays in the atmosphere."
            ),
            new Question(
                    "Which communities can be badly affected when forests disappear?",
                    new String[]{"People who depend on forests for food and income", "Astronauts", "Deep sea fishermen"},
                    0,
                    "Many communities rely on forests for food, shelter, medicine and income, so deforestation can directly harm them."
            ),
            new Question(
                    "What natural disaster risk increases after deforestation?",
                    new String[]{"Volcanic eruptions", "Landslides and flooding", "Earthquakes"},
                    1,
                    "Without tree roots to hold soil in place, deforested areas are more likely to suffer landslides and flooding."
            ),
            new Question(
                    "Why are forests sometimes called the \"lungs\" of the planet?",
                    new String[]{"They produce a large share of the world's oxygen and absorb CO2", "They are shaped like lungs", "They control the weather directly"},
                    0,
                    "Forests take in CO2 and release oxygen, which is why they're often compared to the lungs of the planet."
            ),
            new Question(
                    "What is one way deforestation can be reduced?",
                    new String[]{"Cutting down more trees for paper", "Protecting forests and replanting trees", "Building more roads through forests"},
                    1,
                    "Protecting existing forests and replanting trees both help slow down deforestation."
            ),
            new Question(
                    "Why does protecting forests matter for the future?",
                    new String[]{"It only helps animals, not people", "It helps fight climate change and protects communities", "It has no real benefit"},
                    1,
                    "Forests absorb carbon, support wildlife and provide resources for people, so protecting them benefits both the planet and communities."
            )
    };

    private static final Question[] pollutionQuestions = {
            new Question(
                    "What is pollution?",
                    new String[]{"The introduction of harmful substances into the environment", "A type of renewable energy", "A natural weather pattern"},
                    0,
                    "Pollution happens when harmful substances are released into the air, water or land, usually because of human activity."
            ),
            new Question(
                    "Which of these is a major cause of air pollution?",
                    new String[]{"Vehicle emissions", "Recycling bins", "Solar panels"},
                    0,
                    "Cars, lorries and factories release exhaust fumes that are one of the biggest sources of air pollution."
            ),
            new Question(
                    "What usually causes water pollution?",
                    new String[]{"Clean rainfall", "Chemicals and waste entering rivers and oceans", "Fish swimming naturally"},
                    1,
                    "Water pollution often comes from chemicals, sewage or rubbish being dumped into rivers, lakes and oceans."
            ),
            new Question(
                    "Which type of waste is a common cause of land pollution?",
                    new String[]{"Compost", "Plastic waste that isn't disposed of properly", "Rainwater"},
                    1,
                    "Plastic that ends up in landfill or littered on land takes a very long time to break down and pollutes the soil."
            ),
            new Question(
                    "How can plastic pollution affect ocean life?",
                    new String[]{"It has no effect on animals", "It can injure or kill marine animals", "It helps fish grow faster"},
                    1,
                    "Marine animals can get tangled in plastic or mistake it for food, which can injure or kill them."
            ),
            new Question(
                    "What health problems can air pollution cause in humans?",
                    new String[]{"Better lung capacity", "Breathing problems such as asthma", "Improved eyesight"},
                    1,
                    "Polluted air can irritate the lungs and trigger or worsen conditions like asthma."
            ),
            new Question(
                    "According to health organisations, what is one serious consequence of pollution?",
                    new String[]{"It has no impact on human health", "Millions of deaths each year are linked to pollution", "It only affects plants"},
                    1,
                    "The World Health Organization links millions of deaths a year to pollution-related illnesses."
            ),
            new Question(
                    "What can governments and industries do to reduce pollution?",
                    new String[]{"Use cleaner technologies and reduce emissions", "Increase the amount of waste produced", "Stop monitoring air quality"},
                    0,
                    "Switching to cleaner technology and cutting down emissions are two of the main ways pollution can be reduced at a large scale."
            ),
            new Question(
                    "Which everyday action helps reduce land pollution?",
                    new String[]{"Littering", "Recycling and reducing waste", "Burning rubbish in the garden"},
                    1,
                    "Recycling and producing less waste in the first place both help keep harmful rubbish out of the environment."
            ),
            new Question(
                    "Why is reducing pollution important for sustainability?",
                    new String[]{"It protects both the environment and human health", "It only matters for animals", "It has no connection to sustainability"},
                    0,
                    "Cutting pollution protects ecosystems and keeps people healthier, which is a key part of building a sustainable future."
            )
    };

    private static final Question[] biodiversityQuestions = {
            new Question(
                    "What does biodiversity mean?",
                    new String[]{"The variety of living things on Earth", "The number of countries in the world", "The amount of rainfall in a region"},
                    0,
                    "Biodiversity refers to the wide variety of plants, animals and other living things found on Earth."
            ),
            new Question(
                    "Why is biodiversity important for ecosystems?",
                    new String[]{"It keeps ecosystems balanced and supports life", "It makes ecosystems unstable", "It has no real function"},
                    0,
                    "A wide variety of species keeps ecosystems balanced, since different species rely on each other to survive."
            ),
            new Question(
                    "What happens during biodiversity loss?",
                    new String[]{"New species are constantly created", "Species decline or go extinct", "Ecosystems become more stable"},
                    1,
                    "Biodiversity loss happens when species decline in number or disappear completely, which weakens ecosystems."
            ),
            new Question(
                    "Which of these is a major cause of biodiversity loss?",
                    new String[]{"Habitat destruction", "Planting trees", "Creating nature reserves"},
                    0,
                    "When natural habitats are destroyed, the species that live there have nowhere left to go."
            ),
            new Question(
                    "How can pollution contribute to biodiversity loss?",
                    new String[]{"It improves animal habitats", "It can damage or destroy habitats and harm wildlife", "It has no effect on wildlife"},
                    1,
                    "Pollution can poison water sources and damage habitats, which directly harms the species living there."
            ),
            new Question(
                    "What effect does losing biodiversity have on food chains?",
                    new String[]{"It strengthens food chains", "It disrupts food chains and natural processes", "It has no effect on food chains"},
                    1,
                    "When one species disappears, it can disrupt the entire food chain that depends on it."
            ),
            new Question(
                    "Why does biodiversity matter for food production?",
                    new String[]{"It supports pollination and healthy ecosystems needed to grow food", "It has nothing to do with farming", "It only matters for zoos"},
                    0,
                    "Pollinators like bees and healthy soil ecosystems both rely on biodiversity, and both are essential for growing food."
            ),
            new Question(
                    "Which human activity is a major threat to biodiversity?",
                    new String[]{"Overhunting and overfishing", "Reforestation", "Wildlife conservation"},
                    0,
                    "Taking too many animals from the wild, faster than they can reproduce, is a major driver of biodiversity loss."
            ),
            new Question(
                    "What is one way biodiversity loss can be reduced?",
                    new String[]{"Destroying more natural habitats", "Protecting habitats and endangered species", "Increasing pollution"},
                    1,
                    "Setting up protected areas and conservation programs helps endangered species recover."
            ),
            new Question(
                    "Why is protecting biodiversity essential for humans too?",
                    new String[]{"It supports clean water, medicine and climate stability", "It has no benefit to people", "It only benefits insects"},
                    0,
                    "Biodiversity underpins things people rely on directly, including clean water, medicine and a stable climate."
            )
    };

    private static final Question[] povertyQuestions = {
            new Question(
                    "What does poverty mean?",
                    new String[]{"Having too many resources", "Not having enough resources to meet basic needs", "Living in a big city"},
                    1,
                    "Poverty is the condition where people don't have enough resources to meet basic needs like food, water and shelter."
            ),
            new Question(
                    "Which of these is a common cause of poverty?",
                    new String[]{"Too much rainfall", "Too many holidays", "Unemployment and lack of education"},
                    2,
                    "Unemployment, limited access to education and inequality are among the biggest causes of poverty."
            ),
            new Question(
                    "How can climate change make poverty worse?",
                    new String[]{"It always improves harvests", "It can cause natural disasters that destroy homes and crops", "It has no connection to poverty"},
                    1,
                    "Extreme weather linked to climate change can destroy homes, crops and livelihoods, pushing more people into poverty."
            ),
            new Question(
                    "What basic needs are people in poverty often unable to access?",
                    new String[]{"Luxury holidays", "Wifi and gaming consoles", "Food, clean water and healthcare"},
                    2,
                    "People living in poverty often struggle to access basic needs such as food, clean water, healthcare and education."
            ),
            new Question(
                    "How is poverty connected to sustainability?",
                    new String[]{"Poverty only affects wealthy countries", "People need fair access to resources for a stable future", "Poverty has nothing to do with the environment"},
                    1,
                    "Sustainability depends on people having fair access to resources, which is part of why tackling poverty matters."
            ),
            new Question(
                    "Which group is often hit hardest by poverty?",
                    new String[]{"Tourists", "Large multinational companies", "Vulnerable communities in poorer countries"},
                    2,
                    "Vulnerable communities, especially in lower-income countries, are usually the most affected by poverty."
            ),
            new Question(
                    "What is one effect poverty can have on a person's life?",
                    new String[]{"Guaranteed access to healthcare", "Limited education and opportunities", "Increased free time"},
                    1,
                    "Poverty often limits access to education and job opportunities, making it harder to improve someone's situation."
            ),
            new Question(
                    "Reducing poverty is part of which global initiative?",
                    new String[]{"A private company project", "The Olympic Games", "The United Nations Sustainable Development Goals"},
                    2,
                    "Ending poverty is the first of the United Nations Sustainable Development Goals."
            ),
            new Question(
                    "What can help reduce poverty in communities?",
                    new String[]{"Better access to education and fair opportunities", "Removing schools", "Less access to healthcare"},
                    0,
                    "Improving access to education and creating fairer opportunities are both proven ways to help reduce poverty."
            ),
            new Question(
                    "Why does tackling poverty support sustainability overall?",
                    new String[]{"It helps create stable, healthier communities that can manage resources better", "It has no link to sustainability", "It only benefits one country"},
                    0,
                    "Stable, healthier communities are better able to manage resources responsibly, which links poverty reduction directly to sustainability."
            )
    };

    private static final Question[] resourcesQuestions = {
            new Question(
                    "What does \"overuse of resources\" mean?",
                    new String[]{"Using natural resources faster than the Earth can replace them", "Recycling materials carefully", "Planting more trees than needed"},
                    0,
                    "Overuse happens when resources like water, soil or fossil fuels are used up faster than nature can replace them."
            ),
            new Question(
                    "Which of these is considered a natural resource?",
                    new String[]{"Plastic bags", "Fresh water", "Smartphones"},
                    1,
                    "Fresh water is a natural resource that comes directly from the environment, unlike manufactured products."
            ),
            new Question(
                    "What is a major cause of resource overuse?",
                    new String[]{"High consumption and waste", "Strict recycling laws", "Lower population growth"},
                    0,
                    "Consuming more than necessary and producing a lot of waste are major drivers of resource overuse."
            ),
            new Question(
                    "How does \"fast fashion\" relate to overuse of resources?",
                    new String[]{"It uses very few resources", "It requires large amounts of materials and water to produce quickly", "It only uses recycled materials"},
                    1,
                    "Fast fashion relies on producing huge amounts of clothing quickly, which uses large amounts of water and raw materials."
            ),
            new Question(
                    "What environmental problem can resource overuse lead to?",
                    new String[]{"Habitat destruction and water shortages", "More biodiversity", "Cooler global temperatures"},
                    0,
                    "Overusing resources can damage habitats and cause shortages of things like water that ecosystems depend on."
            ),
            new Question(
                    "How can overusing resources affect poorer communities?",
                    new String[]{"It has no effect on them", "Water shortages and rising costs can make life harder", "It always makes resources cheaper for them"},
                    1,
                    "When resources become scarce, prices often rise, and poorer communities are usually hit the hardest."
            ),
            new Question(
                    "Which of these helps reduce resource overuse?",
                    new String[]{"Buying more single-use products", "Reducing waste and reusing materials", "Ignoring how much we consume"},
                    1,
                    "Reducing waste and reusing materials both help resources last longer and lower the pressure on the environment."
            ),
            new Question(
                    "Why do fossil fuels count as a resource that can be overused?",
                    new String[]{"They are unlimited and renew instantly", "They take millions of years to form and are being used up quickly", "They are not used by humans"},
                    1,
                    "Fossil fuels take millions of years to form naturally, so using them up quickly means they can't be replaced in time."
            ),
            new Question(
                    "What does it mean to use resources \"sustainably\"?",
                    new String[]{"Using them faster than they can be replaced", "Using them in a way that doesn't run them out for future generations", "Avoiding the use of any resources at all"},
                    1,
                    "Using resources sustainably means managing them so there's still enough left for future generations."
            ),
            new Question(
                    "Why does using resources sustainably matter for the future?",
                    new String[]{"It ensures future generations will still have access to what they need", "It only matters for businesses", "It has no long-term benefit"},
                    0,
                    "Managing resources carefully now means there's a better chance future generations will have what they need too."
            )
    };
}
