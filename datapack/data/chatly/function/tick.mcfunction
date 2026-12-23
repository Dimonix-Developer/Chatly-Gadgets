scoreboard players enable @a chatly_spk
scoreboard players enable @a chatly_phn
scoreboard players enable @a chatly_pc
scoreboard players enable @a chatly_tv
scoreboard players enable @a chatly_cam
scoreboard players enable @a chatly_lamp
execute as @a[scores={chatly_spk=1..}] at @s run function chatly:place/speaker
execute as @a[scores={chatly_phn=1..}] at @s run function chatly:place/phone
execute as @a[scores={chatly_pc=1..}] at @s run function chatly:place/pc
execute as @a[scores={chatly_tv=1..}] at @s run function chatly:place/tv
execute as @a[scores={chatly_cam=1..}] at @s run function chatly:place/camera
execute as @a[scores={chatly_lamp=1..}] at @s run function chatly:place/lamp
scoreboard players set @a chatly_spk 0
scoreboard players set @a chatly_phn 0
scoreboard players set @a chatly_pc 0
scoreboard players set @a chatly_tv 0
scoreboard players set @a chatly_cam 0
scoreboard players set @a chatly_lamp 0
