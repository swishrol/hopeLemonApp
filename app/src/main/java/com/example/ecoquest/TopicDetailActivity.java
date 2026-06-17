package com.example.ecoquest;
import android.graphics.Color;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class TopicDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_topic_detail);

        String topic = getIntent().getStringExtra("topic");

        Button quizButton = findViewById(R.id.quizButton);
        quizButton.setOnClickListener(v -> {
            Intent intent = new Intent(TopicDetailActivity.this, QuizActivity.class);
            intent.putExtra("topic", topic);
            startActivity(intent);
        });

        TextView title = findViewById(R.id.topicTitle);
        TextView whatIs = findViewById(R.id.whatIsText);
        title.setTextColor(Color.parseColor("#000000"));
        whatIs.setTextColor(Color.parseColor("#000000"));

        if (topic.equals("climate")) {
            title.setText("Climate Change");
            whatIs.setText("1. What is climate change?\n" +
                    "\n" +
                    "Climate change refers to long-term changes in Earth’s temperature and weather patterns. While the climate has changed naturally over thousands of years, scientists agree that the current rapid warming is mainly caused by human activities. According to organizations like NASA and United Nations, global temperatures have risen significantly since the late 19th century, especially in recent decades.\n" +
                    "\n" +
                    "2. Causes of climate change\n" +
                    "\n" +
                    "The main cause of modern climate change is the increase in greenhouse gases such as carbon dioxide (CO₂). These gases are released when humans burn fossil fuels like coal, oil, and gas for energy, transport, and industry. Deforestation also contributes by reducing the number of trees that absorb CO₂. As a result, more heat gets trapped in the atmosphere, leading to global warming.\n" +
                    "\n" +
                    "3. Effects on the environment\n" +
                    "\n" +
                    "Climate change has many serious effects on the environment. These include rising sea levels due to melting ice caps, more extreme weather events such as hurricanes and heatwaves, and changes in rainfall patterns. Ecosystems are also affected, with many plant and animal species struggling to survive as their habitats change or disappear.\n" +
                    "\n" +
                    "4. Impact on people\n" +
                    "\n" +
                    "Climate change does not only affect nature—it also impacts human lives. It can lead to food shortages, water scarcity, and increased health risks. Vulnerable communities, especially in poorer countries, are often the most affected. For example, rising sea levels can flood coastal cities, forcing people to relocate and disrupting entire communities.\n" +
                    "\n" +
                    "5. What can be done?\n" +
                    "\n" +
                    "There are many ways to reduce the impact of climate change. Governments can invest in renewable energy like solar and wind power, while individuals can reduce their carbon footprint by using less energy, recycling, and choosing sustainable transport options. International agreements like the Paris Agreement aim to limit global warming and encourage countries to take action together.");
        }

        else if (topic.equals("deforestation")) {
            title.setText("Deforestation");
            whatIs.setText(
                    "1. What is deforestation?\n\n" +
                            "Deforestation is the large-scale clearing or removal of forests, usually to convert the land into farms, roads, cities or other uses. Forests are important because they support wildlife, store carbon and provide resources for people.\n\n" +

                            "2. Causes of deforestation\n\n" +
                            "The main cause of deforestation is agriculture. Large areas of forest are cleared to grow crops or raise livestock. Other causes include logging, mining, building roads and urban expansion.\n\n" +

                            "3. Environmental effects\n\n" +
                            "Deforestation reduces biodiversity because many animals and plants lose their habitats. It also increases carbon dioxide in the atmosphere because there are fewer trees to absorb it, which contributes to climate change.\n\n" +

                            "4. Impact on people\n\n" +
                            "Deforestation can affect communities that depend on forests for food, shelter, medicine and income. It can also increase the risk of flooding, landslides and soil erosion.\n\n" +

                            "5. Why it matters\n\n" +
                            "Protecting forests helps reduce climate change, preserve biodiversity and support people who rely on forest ecosystems. Forests are important for both the environment and future generations."
            );
        }

        else if (topic.equals("pollution")) {
            title.setText("Pollution");
            whatIs.setText(
                    "1. What is pollution?\n\n" +
                            "Pollution is the introduction of harmful substances into the environment that can damage living organisms and ecosystems. According to the United Nations Environment Programme (UNEP), pollution affects air, water and land, and is largely caused by human activities such as industry, transport and waste disposal.\n\n" +

                            "2. Types of pollution\n\n" +
                            "There are several main types of pollution. Air pollution comes from vehicle emissions and factories, water pollution comes from chemicals and waste entering rivers and oceans, and land pollution is caused by improper disposal of waste such as plastics. Each type affects different parts of the environment.\n\n" +

                            "3. Environmental effects\n\n" +
                            "Pollution has major impacts on the environment. It can harm wildlife, damage ecosystems and reduce biodiversity. For example, plastic pollution in oceans can injure or kill marine animals, while air pollution contributes to climate change and acid rain.\n\n" +

                            "4. Impact on people\n\n" +
                            "Pollution also affects human health. Air pollution can cause breathing problems and diseases such as asthma, while contaminated water can lead to serious illnesses. The World Health Organization (WHO) reports that millions of people die each year due to pollution-related health issues.\n\n" +

                            "5. Why it matters\n\n" +
                            "Reducing pollution is essential for protecting both the environment and human health. By controlling waste, reducing emissions and using cleaner technologies, societies can create a safer and more sustainable future."
            );
        }

        else if (topic.equals("biodiversity")) {
            title.setText("Loss of Biodiversity");

            whatIs.setText(
                    "1. What is biodiversity?\n\n" +
                            "Biodiversity refers to the variety of living things on Earth, including plants, animals and microorganisms. It is important because it keeps ecosystems balanced and supports life.\n\n" +

                            "2. What is biodiversity loss?\n\n" +
                            "Biodiversity loss happens when species decline or go extinct. This reduces the variety of life and weakens ecosystems.\n\n" +

                            "3. Causes of biodiversity loss\n\n" +
                            "Major causes include habitat destruction, pollution, climate change, overhunting and invasive species. Human activities are the main reason biodiversity is decreasing.\n\n" +

                            "4. Environmental effects\n\n" +
                            "When biodiversity is lost, ecosystems become less stable and less able to recover from changes. This can disrupt food chains and natural processes.\n\n" +

                            "5. Why it matters\n\n" +
                            "Biodiversity supports food production, clean water, medicine and climate stability. Protecting it is essential for both the environment and human survival."
            );
        }

        else if (topic.equals("poverty")) {
            title.setText("Poverty");

            whatIs.setText(
                    "1. What is poverty?\n\n" +
                            "Poverty is the condition where people do not have enough resources to meet basic needs such as food, clean water, shelter, healthcare and education.\n\n" +

                            "2. Causes of poverty\n\n" +
                            "Poverty can be caused by many factors including unemployment, lack of education, conflict, inequality and limited access to resources. Natural disasters and climate change can also worsen poverty.\n\n" +

                            "3. Impact on people\n\n" +
                            "People living in poverty often face hunger, poor health, limited education and fewer opportunities. This can make it difficult for them to improve their situation.\n\n" +

                            "4. Link to sustainability\n\n" +
                            "Poverty is connected to sustainability because people need fair access to resources and opportunities. Without this, it is harder to create stable and healthy communities.\n\n" +

                            "5. Why it matters\n\n" +
                            "Reducing poverty helps improve quality of life, supports economic growth and creates more equal societies. It is also one of the United Nations Sustainable Development Goals."
            );
        }
        else if (topic.equals("resources")) {
            title.setText("Overuse of Resources");

            whatIs.setText(
                    "1. What is overuse of resources?\n\n" +
                            "Overuse of resources happens when people use natural resources faster than the Earth can replace them. These resources include water, forests, fossil fuels, minerals, soil and fish.\n\n" +

                            "2. Causes of overuse\n\n" +
                            "Overuse is caused by high consumption, waste, population growth, fast fashion, industrial production and heavy energy use. Many products also require large amounts of resources to make and transport.\n\n" +

                            "3. Environmental effects\n\n" +
                            "Overusing resources can lead to pollution, habitat destruction, water shortages and climate change. It can also reduce biodiversity because ecosystems are damaged when resources are extracted too quickly.\n\n" +

                            "4. Impact on people\n\n" +
                            "Resource overuse can make basic needs harder to access, especially for poorer communities. For example, water shortages and rising energy costs can affect health, food production and quality of life.\n\n" +

                            "5. Why it matters\n\n" +
                            "Using resources sustainably helps protect the planet and ensures future generations will still have access to what they need. This means reducing waste, reusing materials and making smarter choices."
            );
        }
    }
}