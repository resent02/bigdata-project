# ML Results

Task: multiclass classification of `MOST_SEVERE_INJURY` at crash level.

Best model by weighted F1: `model2` with F1=0.8311 and accuracy=0.8707.

Final feature vector count before one-hot expansion: 43.

Dropped columns: direct identifiers, raw dates, high-cardinality street/location text, `CRASH_TYPE`, and all `INJURIES_*` columns. Injury counts and crash type leak the target, while IDs and street text do not generalize well in Spark ML models.

Optimized hyperparameters: `model1` Random Forest tunes `numTrees` and `maxDepth`; `model2` Multinomial Logistic Regression tunes `regParam` and `elasticNetParam`. Each model is evaluated on 4 grid combinations (2×2) with 3-fold cross-validation optimizing weighted F1.

A prediction for one held-out crash sample is exported in `sample_prediction.csv`.
