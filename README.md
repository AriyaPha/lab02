1)give a complete description of AirPurifier class

what should be instance variables?
-model (String)
-serialNo (String)
-fanSpeed (int)
-power (boolean)

what should be instance methods?
-turnOn()
-turnOff()
-setFanSpeed(int speed)

what should be class variables?
-totalPurifiers (int)
-mostPopularModel (String)

what should be class methods?
-getTotalPurifiers()
-getMostPopularModel()

2)for each method proposed above, how do you plan to implement it?
what's needed as inputs? what's to be returned?

-turnOn() : ถ้าเครื่องปิดอยู่ให้เปลี่ยน power เป็น true และตั้ง fanSpeed เป็น 1
input : none
return : void

-turnOff() : ถ้าเครื่องเปิดอยู่ให้เปลี่ยน power เป็น false และตั้ง fanSpeed เป็น 0
input : none
return : void

-setFanSpeed(int speed) : ถ้าเครื่องเปิดอยู่และค่า speed อยู่ระหว่าง 1-3 ให้เปลี่ยนค่า fanSpeed ตามที่รับมา
input : speed (intt)
return : void

getTotalPurifiers() : ส่งค่าจำนวนเครื่องทั้งหมดจากตัวแปร totalPurifiers กลับออกไป
input: none
return: int

getMostPopularModel() : ส่งค่าชื่อรุ่นยอดนิยมจากตัวแปร mostPopularModel กลับออกไป
input: none
return: String
