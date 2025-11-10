<?xml version="1.0" encoding="UTF-8"?>
<tileset version="1.10" tiledversion="1.11.2" name="objets" tilewidth="64" tileheight="64" tilecount="8" columns="0">
 <grid orientation="orthogonal" width="1" height="1"/>
 <tile id="0" type="CoffeeMachine">
  <properties>
   <property name="class" value="CoffeeMachine"/>
  </properties>
  <image source="objets/cafe.png" width="32" height="64"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="0" y="5" width="32" height="54"/>
  </objectgroup>
 </tile>
 <tile id="1" type="Desk">
  <properties>
   <property name="class" value="Desk"/>
  </properties>
  <image source="objets/desk.png" width="64" height="48"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="7" y="33.8182" width="49" height="7.27273"/>
   <object id="2" x="26" y="25.4545">
    <polygon points="0,0 4.18182,8.45455 12.7273,8.18182 13.9091,0.363636"/>
   </object>
  </objectgroup>
 </tile>
 <tile id="2" type="Desk1cup">
  <properties>
   <property name="class" value="Desk1cup"/>
  </properties>
  <image source="objets/desk1cup.png" width="64" height="48"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="7" y="34.4545" width="49" height="5.27273"/>
   <object id="3" x="27.9091" y="25.4545">
    <polygon points="0,0 3.45455,8.27273 9.54545,8.81818 10.0909,0.272727"/>
   </object>
  </objectgroup>
 </tile>
 <tile id="3" type="Desk2cup">
  <properties>
   <property name="class" value="Desk2cup"/>
  </properties>
  <image source="objets/desk2cup.png" width="64" height="48"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="7" y="33.5455" width="49" height="6.63636"/>
   <object id="2" x="27.9091" y="26.6364">
    <polygon points="0,0 3.09091,6.72727 9.45455,6.45455 11.5455,-0.545455"/>
   </object>
  </objectgroup>
 </tile>
 <tile id="4" type="DeskReturn">
  <properties>
   <property name="class" value="DeskReturn"/>
  </properties>
  <image source="objets/deskReturn.png" width="64" height="48"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="7" y="32.1818" width="49" height="4.72727"/>
   <object id="2" x="26.3636" y="38.0909">
    <polygon points="0,0 3.09091,4.63636 9.27273,4.45455 12.1818,0.0909091 11.2727,-2.27273"/>
   </object>
  </objectgroup>
 </tile>
 <tile id="5" type="Eau">
  <properties>
   <property name="class" value="Eau"/>
  </properties>
  <image source="objets/fontaine.png" width="32" height="48"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="6" y="1" width="19" height="45"/>
  </objectgroup>
 </tile>
 <tile id="6" type="Me">
  <properties>
   <property name="class" value="Me"/>
   <property name="speed" type="float" value="3"/>
  </properties>
  <image source="objets/player.png" width="32" height="48"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="4" y="37.5455" width="23" height="3.45455"/>
  </objectgroup>
 </tile>
 <tile id="7" type="Rick">
  <properties>
   <property name="class" value="Rick"/>
  </properties>
  <image source="objets/rick.png" width="32" height="48"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="4" y="37.7273" width="23" height="3.27273"/>
  </objectgroup>
 </tile>
</tileset>
