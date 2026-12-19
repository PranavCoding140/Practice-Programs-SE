'''to understand classification evaluation metrics in ml using python'''
from tensorflow import keras
from keras.datasets import mnist
from keras.utils import to_categorical
from keras.models import Sequential
from keras.layers import Conv2D, MaxPooling2D, Flatten, Dense
from sklearn.metrics import accuracy_score, confusion_matrix, precision_score, recall_score, f1_score, roc_auc_score, roc_curve
import matplotlib.pyplot as plt
import seaborn as sns
(train_X, train_y), (test_X, test_y)=mnist.load_data()
train_X=train_X.reshape((train_X.shape[0], 28, 28, 1)).astype('float32')/255
test_X=test_X.reshape((test_X.shape[0], 28, 28, 1)).astype('float32')/255
train_y=to_categorical(train_y)
test_y=to_categorical(test_y)
model=Sequential([Conv2D(32, (3, 3), activation='relu', input_shape=(28, 28, 1)),
                  MaxPooling2D((2, 2)),
                  Flatten(),
                  Dense(100, activation='relu'),
                  Dense(10, activation='softmax')
                ])
model.compile(optimizer='adam', loss='categorical_crossentropy', metrics=['accuracy'])
model.fit(train_X, train_y, epochs=3, batch_size=200, validation_split=0.2, verbose=2)
y_pred=model.predict(test_X)
y_pred_classes=y_pred.argmax(axis=1)
y_test_classes=test_y.argmax(axis=1)