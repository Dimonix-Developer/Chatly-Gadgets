summon minecraft:item_display ~ ~1 ~ {Tags:["chatly_gadget","chatly_speaker"],item:{id:"minecraft:paper",count:1,components:{"minecraft:item_model":"chatly_gadgets:smart_speaker"}}}
summon minecraft:interaction ~ ~1 ~ {Tags:["chatly_gadget_hitbox","chatly_speaker_hitbox"],width:1.0f,height:1.0f,response:1b}
tellraw @s {"text":"Умная колонка размещена. Нажми ПКМ по ней!","color":"aqua"}