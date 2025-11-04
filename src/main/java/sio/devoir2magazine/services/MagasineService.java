package sio.devoir2magazine.services;

import org.springframework.stereotype.Service;
import sio.devoir2magazine.entities.Article;
import sio.devoir2magazine.entities.Magazine;
import sio.devoir2magazine.repositories.ArticleRepository;
import sio.devoir2magazine.repositories.MagazineRepository;

import java.util.List;

@Service
public class MagasineService
{
    private MagazineRepository magazineRepository;
    private ArticleRepository articleRepository;

    public MagasineService(MagazineRepository magazineRepository ,ArticleRepository articleRepository)
    {
        this.magazineRepository = magazineRepository;
        this.articleRepository = articleRepository;
    }
    public List<Magazine> getAllMagazines()
    {
        return magazineRepository.findAll();
    }

    public List<Article> findByIdMagazine(Magazine magazine)
    {
        return articleRepository.findByIdMagazine(magazine.getId());
    }
}
