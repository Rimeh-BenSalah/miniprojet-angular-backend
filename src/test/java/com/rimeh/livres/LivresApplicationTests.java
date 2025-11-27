package com.rimeh.livres;

import java.text.SimpleDateFormat;



import java.util.Date;



import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import com.rimeh.livres.entities.Livre;
import com.rimeh.livres.entities.Theme;
import com.rimeh.livres.repos.LivreRepository;
import com.rimeh.livres.repos.ThemeRepository;


@SpringBootTest
class LivresApplicationTests {

	@Test
	void contextLoads() {
	}
	@Autowired
	private LivreRepository livreRepository;
	@Autowired
	private ThemeRepository themeRepository;
	//@SuppressWarnings("deprecation")
		@Test
		public void testCreateLivre() throws Exception {
		    Theme theme = new Theme("Conte philosophique");
		    themeRepository.save(theme);

		    Date dateParution = new SimpleDateFormat("yyyy-MM-dd").parse("1943-06-04");

		    Livre liv = new Livre(
		            "Le Petit Prince",
		            "Antoine de Saint-Exupéry",
		            25.0,
		            dateParution,
		            "le prtitprince@gmail.com",
		            theme
		    );

		    livreRepository.save(liv);
		}

   @Test
		public void testFindLivre()
		 {
			 Livre l = livreRepository.findById(1L).get();		  
			 System.out.println(l);
		 }

		@Test
		public void testUpdateLivre()
		 {
			 Livre l =livreRepository.findById(1L).get();
			 l.setPrixLivre(50.0);
			 livreRepository.save(l);
		 }
		
		
	@Test
		public void testDeleteLivre()
		 {
			 livreRepository.deleteById(1L);;
			 
		 }

	   
	@Test
		public void testListerTousLivres()
		 {
			 List<Livre>  livs = livreRepository.findAll();	 
				for (Livre l : livs)
				{
					System.out.println(l);
				}	 
		 }
	 @Test
		public void testFindLivreByNom()
		 {
			List<Livre> livs = livreRepository.findByNomLivre("Les Misérables");
			for(Livre l:livs) {
				System.out.println(l);}
		 }
	 @Test
		public void testFindLivreByNomContains()
		 {
			List<Livre> livs = livreRepository.findByNomLivreContains("p");
			for(Livre l:livs) {
				System.out.println(l);}
		 }
	 @Test
		public void  testfindByNomPrix()
			 {
			List<Livre>  livs = livreRepository.findByNomPrix("Les Misérables", 18.0);
				for (Livre l : livs)
					{
						System.out.println(l);
					}
				
			 }
	 @Test
		public void testfindByTheme()
		 {
			Theme the = new Theme();
			the.setIdThe(1L);			
			List<Livre>  livs = livreRepository.findByTheme(the);
				for (Livre l : livs)
				{
					System.out.println(l);
				}
		 }
	 @Test
		public void findByThemeIdThe()
			 {			
				List<Livre>  livs = livreRepository.findByThemeIdThe(1L);
					for (Livre l : livs)
					{
						System.out.println(l);
					}
		       }
	 @Test
		public void testfindByOrderByNomLivreAsc()
		 {
			List<Livre>  livs =    livreRepository.findByOrderByNomLivreAsc();	 
				for (Livre l : livs)
				{
					System.out.println(l);
				}
		 }
		
		@Test
		public void testTrierLivresNomsPrix()
		 {
			List<Livre>  livs = livreRepository.trierLivresNomsPrix();	 
				for (Livre l : livs)
				{
					System.out.println(l);
				}
		 }
		
}
