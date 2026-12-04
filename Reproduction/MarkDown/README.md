============================================
BREAKOUT - Final Project
CPS 150 - Introduction to Programming
============================================

TEAM MEMBERS:
  1. Jon Zmuda - zmudaj1@udayton.edu
  2. Will Hughes - hughesw4@udayton.edu
  3. Alex Livingston - livingstona4@udayton.edu

--------------------------------------------
ENHANCED FEATURES IMPLEMENTED:
|**ID**|**Feature**|**Description**|
|---|---|---|
To Do

|**E3**|Power-Ups|Occasional drops (wider paddle, extra ball, slow ball, extra<br>life)that thepaddle can catch.|
|**E9**|Multiple Levels|After clearing one brick wall, a new (harder) layout loads<br>instead of endingthegame.|
Done

|**E1**|Multiple Brick Types|Different rows of bricks have different point values and/or<br>colors.|
|**E2**|Increasing Difficulty|The ball speeds up as fewer bricks remain, or with each<br>cleared level.|
|**E4**|Sound Effects|Basic sound plays on brick hit, paddle bounce, life lost, or<br>game over.|
|**E5**|Start Screen|A title/start screen is displayed before thegame begins.|
|**E6**|Pause Functionality|i<br>The player can pause and resume the game with a key<br>press.|
|**E7**|High Score Persistence|The topscore is saved to a file and loaded on the next run.|
|**E8**|Multi-Hit Bricks|Some bricks require more than one hit to destroy (e.g., a<br>hardened/armored brick).|


--------------------------------------------
CONTRIBUTIONS:

Jon Zmuda: 
   1) Keyboard input. Press a, d to move left and right. Press p to pause, r to restart, enter to resume. a, and d to select settings in start menu / pause menu.
   2) Ball collision with Paddle and wall. Paddle is kept within screen bounds. Ball reverses velocity when it hits wall or paddle
   3) Sound effects. Added hit SFX and menu SFX.
   4) Pause / Start Menu. Added menus to the game. The game loop stops updating gameplay
   5) High score persistence. Loads save file on start. When a new high score is saved, it records it to a fi
   6) Armored Bricks. Added hitsRemaining private variable. game destroys brick if it has 0 hits remaining using getter function. 
   7) Started Repo, organized group workload. 


Will:
   1) brick collision detection, including multi-hit brick functionality, proper collision responses, and scoring when bricks are destroyed. 
   2) Increasing Difficulty, making the ball speed up by 10% for every five bricks destroyed.
   3) Game restart functionality, allowing players to press Enter to restart after winning or losing, resetting the bricks, score, lives, and ball speed. 
   4) Updated and maintained the README documentation, including enhanced features, individual contributions, and known bugs.


 Alex: 
   1) Difficulty Scaling and Force Win Dev Tool *Ball Speeds up to Max 8 with each finished Screen* *Dev Tool //Currently Disabled// Was used to test*
   2) PowerUp Spawning, *Random Chance on brick break*, Color Assignment *Also Random between 4 colors*, //Working on Paddle Collison
   



--------------------------------------------
KNOWN BUGS:
  -Repetitive Ball Movement: The ball may become trapped in a repeating loop when no bricks are hit, causing it to follow the same path indefinitely. 
  -Brick Collision Detection: The game does not distinguish between horizontal and vertical brick collisions. As a result, the ball may bounce vertically even when striking the side of a brick.

--------------------------------------------
COMPILATION & RUNNING:
  1. Compile: javac -d Class Java/*.java
  2. Run and Compile:     ./Java/Breakout

--------------------------------------------
REFERENCES:
  - [List any tutorials, videos, or documentation you used]
  - [e.g., "Java Swing documentation: docs.oracle.com/..."]

============================================
