Fixed a few bugs:
- fixed bug where countdowns kept calling their tick handlers near the end and while the game was paused
- fixed mixin not loading on java 17 on 1.20.4 and older, so client animations didnt play and client countdowns and cooldowns never finished on servers
- fixed client game time being frozen on servers and on the title screen on 1.14 to 1.18.2
- changed 1.17 to 1.18.2 to need java 16 instead of java 17