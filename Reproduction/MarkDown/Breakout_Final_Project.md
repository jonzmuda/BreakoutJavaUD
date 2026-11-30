# Final Group Project — Breakout 

_CPS 150 — Introduction to Programming · Spring 2026_ 

**Due Date:** December 3<sup>rd</sup> , 2026 

**Team Size:** 2–3 students 

**Submission:** Upload all .java files and a brief README.txt to Canvas. 

## **Project Overview** 

For your final project, your team will implement a simplified version of the classic arcade game Breakout (also known as Arkanoid) using Java. This project is designed to bring together every major concept you have learned this semester — variables, branching, looping, methods, arrays, and classes/objects — into a single, cohesive program. 

### **What is Breakout?** 

Breakout is one of the most iconic arcade games ever created (Atari, 1976). The gameplay is straightforward: 

- The player controls a paddle that moves left and right along the bottom of the screen. 

- A ball bounces around the screen, reflecting off the walls, the paddle, and the bricks. 

- A wall of bricks occupies the upper portion of the screen. Each brick is destroyed when the ball hits it. 

- The player must keep the ball in play by bouncing it off the paddle. If the ball falls past the bottom of the screen, the player loses a life. 

- The player has a limited number of lives (typically 3). A life is lost each time the ball is missed. 

- The game is won when all bricks are destroyed. The game is lost when the player runs out of lives. 

Your implementation will be a 2D graphical version using Java Swing (a basic graphics library). Skeleton code for the graphical framework is provided so you can focus on game logic. 

## **Functional Requirements** 

Your game must implement the following features. Each is categorized as Core (required for a passing grade) or Enhanced (required for full credit). 

Page 1 

### **Core Requirements (70% of grade)** 

|**ID**|**Requirement**|**Description**|
|---|---|---|
|**C1**|Paddle Movement|The paddle moves left and right via keyboard input (arrow keys or<br>A/D). Thepaddle must not move off-screen.|
|**C2**|Ball Movement|The ball travels continuously in both x and y directions, updating its<br>position everyframe.|
|**C3**|Brick Formation|A grid of bricks (at least 5 columns × 3 rows = 15 bricks) is displayed<br>at the start of thegame.|
|**C4**|Wall Bouncing|The ball bounces off the left, right, and top walls, reversing direction<br>appropriately.|
|**C5**|Paddle Bouncing|The ball bounces upward offthepaddle when the two collide.|
|**C6**|Collision Detection|f<br>The ball destroys a brick on contact, removes that brick, and<br>bounces off it.|
|**C7**|Win/Lose Conditions|f<br>The game ends in a win when all bricks are destroyed. The game<br>ends in a loss when the ball is missed and no lives remain.|
|**C8**|Score Tracking|A score is displayed and incremented each time a brick is destroyed<br>(e.g.,+10pointsper brick).|
|**C9**|Lives Display|The player's remaining lives are displayed on screen and decrease<br>when the ball is missed.|
|**C10**|Game Over Screen|When the game ends, a message is displayed indicating whether the<br>player won or lost,alongwith the final score.|



### **Enhanced Requirements (20% of grade)** 

Implement at least three (3) of the following: 

|**ID**|**Feature**|**Description**|
|---|---|---|
|**E1**|Multiple Brick Types|Different rows of bricks have different point values and/or<br>colors.|
|**E2**|Increasing Difficulty|The ball speeds up as fewer bricks remain, or with each<br>cleared level.|
|**E3**|Power-Ups|Occasional drops (wider paddle, extra ball, slow ball, extra<br>life)that thepaddle can catch.|
|**E4**|Sound Effects|Basic sound plays on brick hit, paddle bounce, life lost, or<br>game over.|
|**E5**|Start Screen|A title/start screen is displayed before thegame begins.|
|**E6**|Pause Functionality|i<br>The player can pause and resume the game with a key<br>press.|
|**E7**|High Score Persistence|The topscore is saved to a file and loaded on the next run.|
|**E8**|Multi-Hit Bricks|Some bricks require more than one hit to destroy (e.g., a<br>hardened/armored brick).|
|**E9**|Multiple Levels|After clearing one brick wall, a new (harder) layout loads<br>instead of endingthegame.|



Page 2 

### **Code Quality & Documentation (10% of grade)** 

- All classes and methods must have Javadoc-style comments explaining their purpose. 

- Variable and method names must be descriptive and meaningful. 

- Code must be well-organized: logic separated into appropriate methods and classes. 

- A README.txt must be included listing team members, enhanced features implemented, known bugs, and a brief description of who worked on what. 

## **Team Expectations** 

Equal Contribution — Every team member must contribute meaningfully to both code and documentation. The README must describe each member's contributions. 

Page 3 

## **Grading Rubric (100 points)** 

### **Core Functionality (70 points)** 

|**Criterion**|**Excellent (Full)**|**Good (75%)**|**Needs Work**<br>**(50%)**|**Missing (0%)**|
|---|---|---|---|---|
|**Paddle**<br>**Movement (7 pts)**|Smooth, bounded<br>movement with<br>responsive<br>controls|Works but<br>occasionally<br>glitchy|Partially<br>implemented or<br>moves off-screen|Not implemented|
|**Ball Movement (7**<br>**pts)**|Ball moves<br>smoothly in both<br>directions|Works with minor<br>issues|Ball moves but<br>behaves<br>incorrectly|Not implemented|
|**Brick Formation**<br>**(7 pts)**|Full grid rendered<br>correctly at game<br>start|Minor visual<br>issues|Fewer bricks than<br>required or<br>misaligned|Not implemented|
|**Wall Bouncing (7**<br>**pts)**|Ball reflects<br>correctly off all<br>three walls|Mostly correct<br>with minor bugs|Bouncing is erratic<br>or incomplete|Not implemented|
|**Paddle Bouncing**<br>**(7 pts)**|Ball reliably<br>bounces off the<br>paddle|Mostly correct,<br>rare misses|Inconsistent or<br>partially working|Not implemented|
|**Collision**<br>**Detection (12 pts)**|Accurate brick hit<br>detection; bricks<br>removed and<br>scored<br>i|Mostly accurate,<br>rare misses<br>i|Inconsistent or<br>partially working<br>i|Not implemented|
|**Win/Lose**<br>**Conditions (8 pts)**|Both conditions<br>correctly trigger<br>game end|One condition<br>works; the other<br>is buggy|Conditions exist<br>but are unreliable|Not implemented|
|**Score Tracking (6**<br>**pts)**|Score increments<br>correctly and<br>displays in real<br>time|Minor display or<br>counting issues|Score exists but is<br>inaccurate|Not implemented|
|**Lives Display (6**<br>**pts)**|Lives display<br>correctly and<br>decrement on a<br>miss|Minor issues|Partially working|Not implemented|
|**Game Over**<br>**Screen (3 pts)**|Clear win/loss<br>message with<br>final score<br>displayed|Message shown<br>but incomplete|Partially<br>implemented|Not implemented|



Page 4 

### **Enhanced Features (20 points)** 

- 3 features required for full credit in this section. 

- Each well-implemented feature: ~7 points (up to 20 total). 

- Partial implementations receive partial credit. 

|**Rating**|**Description**|
|---|---|
|**20pts**|3+ enhanced features fullyimplemented andpolished|
|**15pts**|3 features implemented with minor issues,or 2 featurespolished|
|**10pts**|1–2 features implemented|
|**5pts**|1 featurepartiallyimplemented|
|**0pts**|No enhanced features attempted|



### **Code Quality & Documentation (10 points)** 

|**Criterion**|**Points**|**Description**|
|---|---|---|
|**Comments & Javadoc**|3 pts|All classes and methods documented; inline comments where<br>logic is complex|
|**Naming & Style**|3pts|Descriptive names,consistent formatting,no "magic numbers"|
|**Code Organization**|2 pts|Logic properly separated into methods and classes; no 500-line<br>methods|
|**README**|2pts|Complete: team members,features,contributions,known bugs|



## **Submission Checklist** 

- All .java source files 

- README.txt with team info, feature list, contributions, and known bugs 

- Game compiles and runs without errors 

- Peer evaluation submitted individually (separate form) 

## **Skeleton Code Template** 

The assignment directory includes the base code provided to your team as a starting point for this work. This project uses the graphics framework (Swing/AWT), which should be included in the IDE you are using. 

Your job is to fill in the game logic in the marked // TODO sections. 

Page 5 

### **Quick Reference: File Summary** 

|**File**|**Purpose**|**Key Concepts Used**|
|---|---|---|
|**Breakout.java**|Entry point;creates window|Variables,method calls|
|**Game.java**|Game loop, rendering, input, collision logic<br>i|Loops, branching, arrays, methods,<br>objects|
|**Paddle.java**|Player paddle position and movement<br>i|Classes/objects, variables,<br>branching|
|**Ball.java**|Ballposition,velocity,and bouncing<br>i|Classes/objects,variables|
|**Brick.java**|Individual brickposition, point value,state|Classes/objects,variables|



## **What Code Needs To Be Complete** 

Every // TODO block is a task for your team. Here is a consolidated checklist: 

|**Class**|**TODO Task**|**Difficulty**|
|---|---|---|
|**Paddle**|moveLeft()— decrease x,clampto 0|Easy|
|**Paddle**|moveRight()— increase x,clampto screen width|Easy|
|**Ball**|update()— move x bydx, ybydy|Easy|
|**Game**|checkWallCollisions()— bounce off side/topwalls|Medium|
|**Game**|checkPaddleCollision()— bounce off paddle|Medium|
|**Game**|checkBrickCollisions()— destroybrick,score,bounce|Hard|
|**Game**|checkWinCondition()— all bricks destroyed?|Easy|
|**Game**|checkLoseCondition()— ball below bottom,lose a life|Easy|
|**Game**|Enhanced feature(s)ofyour choice(E1–E9)|Hard|
|**Game**|Drawingenhancements(optional visualpolish)|Medium|



Page 6 

## **Getting Started Guide** 

### **Step 1: Set Up Your Project** 

1. Create a new Java project in your IDE (Eclipse, IntelliJ, VS Code, etc.). 

2. Add all five .java files to your src folder. 

3. Compile and run Breakout.java. You should see a black window with the brick wall, paddle, and ball drawn, plus the HUD text ("Score: 0" and "Lives: 3"). Nothing will move yet — that's expected! 

### **Step 2: Start with the Easy TODOs** 

Begin with the simplest classes to build confidence: 

4. Ball.java — Implement update(). It's two lines. 

5. Paddle.java — Implement moveLeft() and moveRight(). Two simple methods with boundary checks. 

Run the game: the paddle should now move with the arrow keys, and the ball should drift (and fly offscreen — that's the next step). 

### **Step 3: Wire Up the Game Logic** 

Now move into Game.java and tackle the TODOs in this recommended order: 

6. checkWallCollisions() — so the ball stays on screen 

7. checkPaddleCollision() — so the player can keep the ball alive 

8. checkBrickCollisions() — so bricks can be destroyed and scored 

9. checkLoseCondition() — so missing the ball costs a life 

10. checkWinCondition() — so clearing the wall wins the game 

### **Step 4: Test Continuously** 

After completing each TODO, run the game and test. Don't write all the code at once and hope it works. Incremental testing is essential. 

### **Step 5: Add Enhanced Features** 

Once the core game is working, choose at least three enhanced features from the list above and implement them. 

### **Step 6: Polish and Document** 

- Add Javadoc comments to every method you wrote. 

- Clean up variable names and remove any dead code. 

- Write your README.txt. 

Page 7 

