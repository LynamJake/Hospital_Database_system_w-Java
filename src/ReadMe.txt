INTRODUCTION
--------------
My dataset is based around patient records that includes a patients ID, Age, Department, BP's, Heartrate and outcome of admittence.
I used five classes within my project including the conntrol, each serve a unique purpose to the operations of the program.

setModel class
---------------
The set model class is used to store the arraylist witholding the dataset itself. After the file processing class imports the dataset, it is sent here
for storage and a place of refrence for using the data.

Set model is also used for creating new patients within the data set by using a construtor, privated variables and getters/setters. The variables are private
to keep encapsulation intact and all access to data in the class including the arraylist goes through getters and setters. The getter for the dataset
arraylist uses a different way of getting the data, instead of the usual return of data to the method call, I needed to create a way in which the whole 
dataset is made into a copy and returned, this makes encapsulation of the data possiable and allows for an easier implementation for the GUI by allowing me
to upload the set all at once rather than in indivual sections. 

There are three constructors in this class, an empty construtor used for operations such as calling getters. The default construtor, used for new patient
entries and the constructor used for the import of the dataset itself from dataset reader. The constructor parses the information before storing as the dataset
is transfered as a String.

I also have my count variable within my data constructors as it makes it easier to keep track of new entries and the amount of rows within my dataset.
That variables data is passed to the class sumStats where its used accordenly.

Finally I have the delete method within my setModel class aswell, usually I'd include this within the GUI class itself but because it is easier to do the 
operation within the class the data is in and still have it encapsulated, I found it most appropiate to include it here.


DatasetReading class
---------------------
The dataset class is strictly only used for the importing, reading and passing of the orignial dataset. It uses a constructor to import and read the file,
then using a writer class, the file is written out to setModel class. 

Its a simple class with big importance, without it the project wouldn't operate. I've also included a try/catch within the writer method to ensure if the
file isn't writen out accordenly, the user is notified.


SumStats class
---------------
The SumStats class is used to do the summary statistic calcualtions needed for the project. There are four methods that all do different calculations,
The numOfpatients class is used to count the number of patients logged in the dataset (this uses the count variable previously mentioned)
, The averageAge method reads all ages within the dataset and determines the average age of the set. The BPS discharged is more intresting, this one finds
the amount of patients with a saslisc BP over 140 that have been discharged, this exposes the system as anyone with a saslisc BP over 140 is in need of
critical care and shouldn't be discharged. The final method, cardiologyUnder65, is used to calculate the amount of people admitted to cardiology that are under
65 which indicates the amount of people with heart problems under the average age when heart problems first occur.

GUI class
----------
This class is used to create the display, withold button functions and display the dataset itself. I transfer a copy of the dataset using the getter from
setModel. This copy is then turned into a 2d array called tableData, this is used as prep for developing the data into a display table. I use a seperate 
array for my table headers. 

I have 4 buttons within my GUI, ADD ROW, delete, search and Summary stats. ADD ROW is used with the text feild boxes to take in input and upload to the dataset,
It does this by reading all inputs from the text boxes, storing them as a new object of class, setModel and then using the setDataTable method to reset the
copy of the dataset used to ensure the table resets with the latest updated copy of the dataset.

The setDataTable method simply takes the current copy of the dataset within the GUI class and updates it as the offical arrayList in setModel. It proves the use of
running off copies as it keeps encapsulation while also being efficent.

The summary stats button displays all summary stats from the class by using pop up displays provided by javax swing. The data is also always updated to the latest inputs
thanks to the setTableData method.

The delete button, Takes a patients ID from input and uses the delete method previously discusses to remove the patient, then using the setTableData, the table is reset.

Finally the search button is used to search for words related to what is entered  in the search box above. It does this by searching the dataset within the GUI and counting its occurences.


Control class
--------------
My control class is used to call the dataReading class and the GUI.







