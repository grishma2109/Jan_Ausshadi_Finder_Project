package com.janaushadhi.finder.data

data class MedicineData(
    val brandName: String,
    val genericName: String,
    val genericPrice: Int,
    val brandedPrice: Int,
    val savingsPercentage: Int,
    val composition: String,
    val usage: String
)

object MedicineRepository {
    val commonMedicines = listOf(
        MedicineData("Crocin", "Paracetamol", 12, 35, 65, "Paracetamol 500mg", "Pain relief and fever reduction."),
        MedicineData("Augmentin", "Amoxycillin + Potassium Clavulante", 120, 450, 73, "Amoxycillin 500mg + Clavulanic Acid 125mg", "Antibiotic for bacterial infections."),
        MedicineData("Calpol", "Paracetamol", 10, 30, 66, "Paracetamol 650mg", "Treatment of mild to moderate pain and fever."),
        MedicineData("Pan 40", "Pantoprazole", 25, 110, 77, "Pantoprazole 40mg", "Acidity, heartburn, and gastroesophageal reflux disease (GERD)."),
        MedicineData("Voveran", "Diclofenac", 15, 70, 78, "Diclofenac Sodium 50mg", "Non-steroidal anti-inflammatory drug (NSAID) for pain and inflammation."),
        MedicineData("Combiflam", "Ibuprofen + Paracetamol", 18, 55, 67, "Ibuprofen 400mg + Paracetamol 325mg", "Muscle pain, back pain, joint pain, and menstrual cramps."),
        MedicineData("Atarax", "Hydroxyzine", 30, 120, 75, "Hydroxyzine Hydrochloride 25mg", "Anxiety and allergic skin reactions (itching)."),
        MedicineData("Telma 40", "Telmisartan", 35, 145, 75, "Telmisartan 40mg", "High blood pressure (hypertension) and heart health."),
        MedicineData("Glycomet", "Metformin", 20, 85, 76, "Metformin Hydrochloride 500mg", "Type 2 diabetes mellitus."),
        MedicineData("Zyrtec", "Cetirizine", 12, 45, 73, "Cetirizine Hydrochloride 10mg", "Allergic symptoms like runny nose, sneezing, and watery eyes."),
        MedicineData("Lipitor", "Atorvastatin", 45, 210, 78, "Atorvastatin Calcium 10mg", "Lowering cholesterol and reducing the risk of heart disease."),
        MedicineData("Dolo 650", "Paracetamol", 10, 30, 66, "Paracetamol 650mg", "Fever and mild to moderate pain."),
        MedicineData("Saridon", "Propyphenazone + Paracetamol + Caffeine", 12, 40, 70, "Propyphenazone 150mg + Paracetamol 250mg + Caffeine 50mg", "Headache and body ache."),
        MedicineData("Aciloc", "Ranitidine", 8, 35, 77, "Ranitidine 150mg", "Stomach acid, indigestion, and ulcers."),
        MedicineData("Cetzin", "Cetirizine", 10, 45, 78, "Cetirizine 10mg", "Allergies, hay fever, and cold symptoms."),
        MedicineData("Econorm", "Saccharomyces Boulardii", 40, 150, 73, "Saccharomyces boulardii 250mg", "Probiotic for diarrhea and gut health."),
        MedicineData("Allegra", "Fexofenadine", 45, 180, 75, "Fexofenadine Hydrochloride 120mg", "Non-drowsy allergy relief."),
        MedicineData("Dexorange", "Ferric Ammonium Citrate + Vit B12 + Folic Acid", 90, 220, 59, "Iron 32.8mg + Vit B12 7.5mcg + Folic Acid 0.5mg", "Iron deficiency anemia.")
    )
}
