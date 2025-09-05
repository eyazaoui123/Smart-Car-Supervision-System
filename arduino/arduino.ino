#include<ESP32Servo.h>
#include <Arduino.h>
#include <WiFi.h>
#include <WiFiMulti.h>
#include <HTTPClient.h>
#define USE_SERIAL Serial

const int capteurPluiePin = 33; // Broche analogique où est connecté le capteur de pluie
WiFiMulti wifiMulti;
/*const char* ssid = "TOPNET_8CB8";
const char* password = "1khvp7t9f8";
const char* serverUrl = "192.168.1.21";*/
const char* ssid = "Infinix HOT 20";
const char* password = "motdepasse";
const char* serverUrl = "192.168.175.196";
int port = 9080;
const int trigPin1 = 5; // Define Trig pin
const int echoPin1 = 18;
const int trigPin2 = 21; // Define Trig pin
const int echoPin2 = 19; // Define Echo pin
Servo myservo;
int pos = 0;
const int seuilPluie = 500;    // Seuil de détection de pluie, ajustez selon vos besoins
int servopin=13;
#define PIN_MQ2 32



void setup() {
  
myservo.attach(servopin);
  pinMode(capteurPluiePin, INPUT); // Définir la broche du capteur de pluie comme une entrée
  pinMode(trigPin1, OUTPUT); // Set Trig pin as OUTPUT
  pinMode(echoPin1, INPUT); // Set Echo pin as INPUT
  pinMode(trigPin2, OUTPUT); // Set Trig pin as OUTPUT

  pinMode(echoPin2, INPUT); 
  pinMode(PIN_MQ2, INPUT);
  Serial.begin(9600);
  WiFi.begin(ssid, password);
  while (WiFi.status() != WL_CONNECTED) {
    delay(100);
    Serial.println("Connecting to WiFi...");  }
  Serial.println("Connected to WiFi");

    wifiMulti.addAP("SSID", "PASSWORD");
 
}

void loop() {
    Serial.println("****************");
  int valeurCapteurPluie = analogRead(capteurPluiePin); // Lire la valeur analogique du capteur
Serial.println(valeurCapteurPluie);

  int value = analogRead(PIN_MQ2);
  Serial.println("VALUE FUMEE  - " + String(value));
  digitalWrite(trigPin1, LOW); // Ensure the Trig pin is low for a short time to stabilize
  delayMicroseconds(2);
  
  digitalWrite(trigPin1, HIGH); // Send a 10 microsecond pulse to trigger the sensor
  delayMicroseconds(10);
  digitalWrite(trigPin1, LOW);
  
  long duration1 = pulseIn(echoPin1, HIGH); // Measure the time it takes for the pulse to return
  int distance1 = duration1 * 0.034 / 2; // Calculate the distance in centimeters
  
  Serial.print("Distance avant : ");
  Serial.print(distance1);
  Serial.println(" cm");

  digitalWrite(trigPin2, LOW); // Ensure the Trig pin is low for a short time to stabilize
  delayMicroseconds(2);
  
  digitalWrite(trigPin2, HIGH); // Send a 10 microsecond pulse to trigger the sensor
  delayMicroseconds(10);
  digitalWrite(trigPin2, LOW);
  
  long duration2 = pulseIn(echoPin2, HIGH); // Measure the time it takes for the pulse to return
  int distance2 = duration2 * 0.034 / 2; // Calculate the distance in centimeters
  
  Serial.print("Distance arriere: ");
  Serial.print(distance2);
  Serial.println(" cm");
  
 if(value>3000){value=2;}
 else{value=0;}
   
  if (valeurCapteurPluie<3000) {
   // Serial.println(valeurCapteurPluie);
    for (pos = 0; pos <= 180; pos += 1) { // goes from 0 degrees to 180 degrees
    // in steps of 1 degree
    myservo.write(pos);              // tell servo to go to position in variable 'pos'
    delay(15);                       // waits 15 ms for the servo to reach the position
  }
  for (pos = 180; pos >= 0; pos -= 1) { // goes from 180 degrees to 0 degrees
    myservo.write(pos);              // tell servo to go to position in variable 'pos'
    delay(15);                       // waits 15 ms for the servo to reach the position
  }
 
    // Ajoutez ici le code que vous souhaitez exécuter lorsqu'il pleut
  } else {
    Serial.println("Il ne pleut pas.");
    // Ajoutez ici le code que vous souhaitez exécuter lorsqu'il ne pleut pas}
  }

 if((WiFi.status()== WL_CONNECTED)) {
/*
        HTTPClient http;
http.begin(serverUrl);
  http.addHeader("Content-Type", "application/json");      
  int httpResponseCode = http.POST(payload);
  if (httpResponseCode > 0) {
    Serial.println("HTTP POST Success");
  } else {
    Serial.println("HTTP POST Failed");
  }
  http.end();
Serial.println("data sended");*/
 HTTPClient http;
String endpoint = "/api/data/user/test";
  String data = "fumee="+String(value)+"&ultrason1="+String(distance1)+"&ultrason2="+String(distance2);
http.begin("http://" + String(serverUrl) + ":" + String(port) + endpoint);
  http.addHeader("Content-Type", "application/x-www-form-urlencoded");
  int statusCode = http.POST(data);
  // Delay for some time
        
    
      http.end();}

  delay(10); // Attendre
}
