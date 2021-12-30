package me.shivamcode.shivamplugin;

import java.util.Arrays;
import java.util.Iterator;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;

public class ShivamRecipies {
	
	ShivamPlugin plugin;
	SettingsManager settings = SettingsManager.getInstance();;
	@SuppressWarnings("deprecation")
	public ShivamRecipies(ShivamPlugin instance) {
		this.plugin = instance;
		Bukkit.resetRecipes();
		
		Iterator<Recipe> iter = Bukkit.getServer().recipeIterator();
		while (iter.hasNext()) {
		  Recipe r = iter.next();
		  for (Material mat : Arrays.asList(Material.BOOK_AND_QUILL, Material.WRITTEN_BOOK)) if (r.getResult().getTypeId() == mat.getId()) iter.remove();
		}
		
		ItemStack superIron = new ItemStack(Material.IRON_BARDING, 1);
		ItemMeta superIronMeta = superIron.getItemMeta();
		superIronMeta.setDisplayName(ChatColor.RESET + "Super Iron");
		superIronMeta.setLore(Arrays.asList("", ChatColor.RESET + "This craft was made of", ChatColor.RESET + "81 iron ingots.", ""));
		superIron.setItemMeta(superIronMeta);
		ShapedRecipe superIronRecipe = new ShapedRecipe(superIron);
		superIronRecipe.shape("@@@", "@@@", "@@@");
		superIronRecipe.setIngredient('@', Material.IRON_BLOCK);
		
		ItemStack superIronHelmet = new ItemStack(Material.IRON_HELMET);
		ItemMeta superIronHelmetMeta = superIronHelmet.getItemMeta();
		superIronHelmetMeta.setDisplayName(ChatColor.RESET + "Super Iron Helmet");
		superIronHelmetMeta.setLore(Arrays.asList("", ChatColor.RESET + "This armor piece was made of", ChatColor.RESET + "super iron.", ""));
		superIronHelmet.setItemMeta(superIronHelmetMeta);
		superIronHelmet.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 3);
		superIronHelmet.addUnsafeEnchantment(Enchantment.PROTECTION_EXPLOSIONS, 3);
		superIronHelmet.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 3);
		superIronHelmet.addUnsafeEnchantment(Enchantment.PROTECTION_PROJECTILE, 3);
		superIronHelmet.addUnsafeEnchantment(Enchantment.DURABILITY, 3);
		ShapedRecipe superIronHelmetRecipe = new ShapedRecipe(superIronHelmet);
		superIronHelmetRecipe.shape("@@@", "@ @");
		superIronHelmetRecipe.setIngredient('@', Material.IRON_BARDING);
		
		ItemStack superIronChestplate = new ItemStack(Material.IRON_CHESTPLATE);
		ItemMeta superIronChestplateMeta = superIronChestplate.getItemMeta();
		superIronChestplateMeta.setDisplayName(ChatColor.RESET + "Super Iron Chestplate");
		superIronChestplateMeta.setLore(Arrays.asList("", ChatColor.RESET + "This armor piece was made of", ChatColor.RESET + "super iron.", ""));
		superIronChestplate.setItemMeta(superIronChestplateMeta);
		superIronChestplate.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 3);
		superIronChestplate.addUnsafeEnchantment(Enchantment.PROTECTION_EXPLOSIONS, 3);
		superIronChestplate.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 3);
		superIronChestplate.addUnsafeEnchantment(Enchantment.PROTECTION_PROJECTILE, 3);
		superIronChestplate.addUnsafeEnchantment(Enchantment.DURABILITY, 3);
		ShapedRecipe superIronChestplateRecipe = new ShapedRecipe(superIronChestplate);
		superIronChestplateRecipe.shape("@ @", "@@@", "@@@");
		superIronChestplateRecipe.setIngredient('@', Material.IRON_BARDING);
		
		ItemStack superIronLeggings = new ItemStack(Material.IRON_LEGGINGS);
		ItemMeta superIronLeggingsMeta = superIronLeggings.getItemMeta();
		superIronLeggingsMeta.setDisplayName(ChatColor.RESET + "Super Iron Leggings");
		superIronLeggingsMeta.setLore(Arrays.asList("", ChatColor.RESET + "This armor piece was made of", ChatColor.RESET + "super iron.", ""));
		superIronLeggings.setItemMeta(superIronLeggingsMeta);
		superIronLeggings.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 3);
		superIronLeggings.addUnsafeEnchantment(Enchantment.PROTECTION_EXPLOSIONS, 3);
		superIronLeggings.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 3);
		superIronLeggings.addUnsafeEnchantment(Enchantment.PROTECTION_PROJECTILE, 3);
		superIronLeggings.addUnsafeEnchantment(Enchantment.DURABILITY, 3);
		ShapedRecipe superIronLeggingsRecipe = new ShapedRecipe(superIronLeggings);
		superIronLeggingsRecipe.shape("@@@", "@ @", "@ @");
		superIronLeggingsRecipe.setIngredient('@', Material.IRON_BARDING);
		
		ItemStack superIronBoots = new ItemStack(Material.IRON_BOOTS);
		ItemMeta superIronBootsMeta = superIronBoots.getItemMeta();
		superIronBootsMeta.setDisplayName(ChatColor.RESET + "Super Iron Boots");
		superIronBootsMeta.setLore(Arrays.asList("", ChatColor.RESET + "This armor piece was made of", ChatColor.RESET + "super iron.", ""));
		superIronBoots.setItemMeta(superIronBootsMeta);
		superIronBoots.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 3);
		superIronBoots.addUnsafeEnchantment(Enchantment.PROTECTION_EXPLOSIONS, 3);
		superIronBoots.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 3);
		superIronBoots.addUnsafeEnchantment(Enchantment.PROTECTION_PROJECTILE, 3);
		superIronBoots.addUnsafeEnchantment(Enchantment.PROTECTION_FALL, 3);
		superIronBoots.addUnsafeEnchantment(Enchantment.DURABILITY, 3);
		ShapedRecipe superIronBootsRecipe = new ShapedRecipe(superIronBoots);
		superIronBootsRecipe.shape("@ @", "@ @");
		superIronBootsRecipe.setIngredient('@', Material.IRON_BARDING);
		
		Bukkit.getServer().addRecipe(superIronRecipe);
		Bukkit.getServer().addRecipe(superIronHelmetRecipe);
		Bukkit.getServer().addRecipe(superIronChestplateRecipe);
		Bukkit.getServer().addRecipe(superIronLeggingsRecipe);
		Bukkit.getServer().addRecipe(superIronBootsRecipe);
		
		ItemStack superDiamond = new ItemStack(Material.DIAMOND_BARDING, 1);
		ItemMeta superDiamondMeta = superDiamond.getItemMeta();
		superDiamondMeta.setDisplayName(ChatColor.RESET + "Super Diamond");
		superDiamondMeta.setLore(Arrays.asList("", ChatColor.RESET + "This craft was made of", ChatColor.RESET + "81 diamonds.", ""));
		superDiamond.setItemMeta(superDiamondMeta);
		ShapedRecipe superDiamondRecipe = new ShapedRecipe(superDiamond);
		superDiamondRecipe.shape("@@@", "@@@", "@@@");
		superDiamondRecipe.setIngredient('@', Material.DIAMOND_BLOCK);
		
		ItemStack superDiamondHelmet = new ItemStack(Material.DIAMOND_HELMET);
		ItemMeta superDiamondHelmetMeta = superDiamondHelmet.getItemMeta();
		superDiamondHelmetMeta.setDisplayName(ChatColor.RESET + "Super Diamond Helmet");
		superDiamondHelmetMeta.setLore(Arrays.asList("", ChatColor.RESET + "This armor piece was made of", ChatColor.RESET + "super diamond.", ""));
		superDiamondHelmet.setItemMeta(superDiamondHelmetMeta);
		superDiamondHelmet.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4);
		superDiamondHelmet.addUnsafeEnchantment(Enchantment.PROTECTION_EXPLOSIONS, 4);
		superDiamondHelmet.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 4);
		superDiamondHelmet.addUnsafeEnchantment(Enchantment.PROTECTION_PROJECTILE, 4);
		superDiamondHelmet.addUnsafeEnchantment(Enchantment.DURABILITY, 4);
		ShapedRecipe superDiamondHelmetRecipe = new ShapedRecipe(superDiamondHelmet);
		superDiamondHelmetRecipe.shape("@@@", "@ @");
		superDiamondHelmetRecipe.setIngredient('@', Material.DIAMOND_BARDING);
		
		ItemStack superDiamondChestplate = new ItemStack(Material.DIAMOND_CHESTPLATE);
		ItemMeta superDiamondChestplateMeta = superDiamondChestplate.getItemMeta();
		superDiamondChestplateMeta.setDisplayName(ChatColor.RESET + "Super Diamond Chestplate");
		superDiamondChestplateMeta.setLore(Arrays.asList("", ChatColor.RESET + "This armor piece was made of", ChatColor.RESET + "super diamond.", ""));
		superDiamondChestplate.setItemMeta(superDiamondChestplateMeta);
		superDiamondChestplate.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4);
		superDiamondChestplate.addUnsafeEnchantment(Enchantment.PROTECTION_EXPLOSIONS, 4);
		superDiamondChestplate.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 4);
		superDiamondChestplate.addUnsafeEnchantment(Enchantment.PROTECTION_PROJECTILE, 4);
		superDiamondChestplate.addUnsafeEnchantment(Enchantment.DURABILITY, 4);
		ShapedRecipe superDiamondChestplateRecipe = new ShapedRecipe(superDiamondChestplate);
		superDiamondChestplateRecipe.shape("@ @", "@@@", "@@@");
		superDiamondChestplateRecipe.setIngredient('@', Material.DIAMOND_BARDING);
		
		ItemStack superDiamondLeggings = new ItemStack(Material.DIAMOND_LEGGINGS);
		ItemMeta superDiamondLeggingsMeta = superDiamondLeggings.getItemMeta();
		superDiamondLeggingsMeta.setDisplayName(ChatColor.RESET + "Super Diamond Leggings");
		superDiamondLeggingsMeta.setLore(Arrays.asList("", ChatColor.RESET + "This armor piece was made of", ChatColor.RESET + "super diamond.", ""));
		superDiamondLeggings.setItemMeta(superDiamondLeggingsMeta);
		superDiamondLeggings.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4);
		superDiamondLeggings.addUnsafeEnchantment(Enchantment.PROTECTION_EXPLOSIONS, 4);
		superDiamondLeggings.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 4);
		superDiamondLeggings.addUnsafeEnchantment(Enchantment.PROTECTION_PROJECTILE, 4);
		superDiamondLeggings.addUnsafeEnchantment(Enchantment.DURABILITY, 4);
		ShapedRecipe superDiamondLeggingsRecipe = new ShapedRecipe(superDiamondLeggings);
		superDiamondLeggingsRecipe.shape("@@@", "@ @", "@ @");
		superDiamondLeggingsRecipe.setIngredient('@', Material.DIAMOND_BARDING);
		
		ItemStack superDiamondBoots = new ItemStack(Material.DIAMOND_BOOTS);
		ItemMeta superDiamondBootsMeta = superDiamondBoots.getItemMeta();
		superDiamondBootsMeta.setDisplayName(ChatColor.RESET + "Super Diamond Boots");
		superDiamondBootsMeta.setLore(Arrays.asList("", ChatColor.RESET + "This armor piece was made of", ChatColor.RESET + "super diamond.", ""));
		superDiamondBoots.setItemMeta(superDiamondBootsMeta);
		superDiamondBoots.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 4);
		superDiamondBoots.addUnsafeEnchantment(Enchantment.PROTECTION_EXPLOSIONS, 4);
		superDiamondBoots.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 4);
		superDiamondBoots.addUnsafeEnchantment(Enchantment.PROTECTION_PROJECTILE, 4);
		superDiamondBoots.addUnsafeEnchantment(Enchantment.PROTECTION_FALL, 4);
		superDiamondBoots.addUnsafeEnchantment(Enchantment.DURABILITY, 4);
		ShapedRecipe superDiamondBootsRecipe = new ShapedRecipe(superDiamondBoots);
		superDiamondBootsRecipe.shape("@ @", "@ @");
		superDiamondBootsRecipe.setIngredient('@', Material.DIAMOND_BARDING);
		
		Bukkit.getServer().addRecipe(superDiamondRecipe);
		Bukkit.getServer().addRecipe(superDiamondHelmetRecipe);
		Bukkit.getServer().addRecipe(superDiamondChestplateRecipe);
		Bukkit.getServer().addRecipe(superDiamondLeggingsRecipe);
		Bukkit.getServer().addRecipe(superDiamondBootsRecipe);
		
		ItemStack fireHelmet = new ItemStack(Material.LEATHER_HELMET, 1);
		LeatherArmorMeta fireHelmetMeta = (LeatherArmorMeta) fireHelmet.getItemMeta();
		fireHelmetMeta.setDisplayName(ChatColor.RESET + "Fire Helmet");
		fireHelmetMeta.setColor(Color.ORANGE);
		fireHelmetMeta.setLore(Arrays.asList("", ChatColor.GOLD + "This armor piece gives", ChatColor.GOLD + "extra fire protection.", ""));
		fireHelmet.setItemMeta(fireHelmetMeta);
		fireHelmet.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 5);
		fireHelmet.addUnsafeEnchantment(Enchantment.DURABILITY, 7);
		fireHelmet.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 2);
		ShapedRecipe fireHelmetRecipe = new ShapedRecipe(fireHelmet);
		fireHelmetRecipe.shape("@@@", "@ @");
		fireHelmetRecipe.setIngredient('@', Material.LAVA_BUCKET);
		
		ItemStack fireChestplate = new ItemStack(Material.LEATHER_CHESTPLATE, 1);
		LeatherArmorMeta fireChestplateMeta = (LeatherArmorMeta) fireChestplate.getItemMeta();
		fireChestplateMeta.setDisplayName(ChatColor.RESET + "Fire Chestplate");
		fireChestplateMeta.setColor(Color.ORANGE);
		fireChestplateMeta.setLore(Arrays.asList("", ChatColor.GOLD + "This armor piece gives", ChatColor.GOLD + "extra fire protection.", ""));
		fireChestplate.setItemMeta(fireChestplateMeta);
		fireChestplate.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 5);
		fireChestplate.addUnsafeEnchantment(Enchantment.DURABILITY, 7);
		fireChestplate.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 2);
		ShapedRecipe fireChestplateRecipe = new ShapedRecipe(fireChestplate);
		fireChestplateRecipe.shape("@ @", "@@@", "@@@");
		fireChestplateRecipe.setIngredient('@', Material.LAVA_BUCKET);
		
		ItemStack fireLeggings = new ItemStack(Material.LEATHER_LEGGINGS, 1);
		LeatherArmorMeta fireLeggingsMeta = (LeatherArmorMeta) fireLeggings.getItemMeta();
		fireLeggingsMeta.setDisplayName(ChatColor.RESET + "Fire Leggings");
		fireLeggingsMeta.setColor(Color.ORANGE);
		fireLeggingsMeta.setLore(Arrays.asList("", ChatColor.GOLD + "This armor piece gives", ChatColor.GOLD + "extra fire protection.", ""));
		fireLeggings.setItemMeta(fireLeggingsMeta);
		fireLeggings.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 5);
		fireLeggings.addUnsafeEnchantment(Enchantment.DURABILITY, 7);
		fireLeggings.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 2);
		ShapedRecipe fireLeggingsRecipe = new ShapedRecipe(fireLeggings);
		fireLeggingsRecipe.shape("@@@", "@ @", "@ @");
		fireLeggingsRecipe.setIngredient('@', Material.LAVA_BUCKET);
		
		ItemStack fireBoots = new ItemStack(Material.LEATHER_BOOTS, 1);
		LeatherArmorMeta fireBootsMeta = (LeatherArmorMeta) fireBoots.getItemMeta();
		fireBootsMeta.setDisplayName(ChatColor.RESET + "Fire Boots");
		fireBootsMeta.setColor(Color.ORANGE);
		fireBootsMeta.setLore(Arrays.asList("", ChatColor.GOLD + "This armor piece gives", ChatColor.GOLD + "extra fire protection.", ""));
		fireBoots.setItemMeta(fireBootsMeta);
		fireBoots.addUnsafeEnchantment(Enchantment.PROTECTION_FIRE, 5);
		fireBoots.addUnsafeEnchantment(Enchantment.DURABILITY, 7);
		fireBoots.addUnsafeEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 2);
		ShapedRecipe fireBootsRecipe = new ShapedRecipe(fireBoots);
		fireBootsRecipe.shape("@ @", "@ @");
		fireBootsRecipe.setIngredient('@', Material.LAVA_BUCKET);
		
		Bukkit.getServer().addRecipe(fireHelmetRecipe);
		Bukkit.getServer().addRecipe(fireChestplateRecipe);
		Bukkit.getServer().addRecipe(fireLeggingsRecipe);
		Bukkit.getServer().addRecipe(fireBootsRecipe);
	}
}
