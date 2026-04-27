package zielinskin.common.web;


import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import zielinskin.common.logic.CrudService;

import java.util.List;
import java.util.NoSuchElementException;

public abstract class AbstractCrudController<V, ID, S extends CrudService<V, ID>> {
    protected final S service;

    public AbstractCrudController(S service) {
        this.service = service;
    }

    @RequestMapping(method = {RequestMethod.POST, RequestMethod.PUT})
    public V save(@RequestBody V view) {
        return service.save(view);
    }

    @GetMapping()
    public List<V> get() {
        return service.get();
    }

    @GetMapping("/{id}")
    public V get(@PathVariable("id") ID id) {
        return service.get(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,
                                id.toString()));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") ID id) {
        service.delete(id);
    }

    @RequestMapping(method = {RequestMethod.POST, RequestMethod.PUT}, value = "/bulk")
    public void saveBulk(@RequestBody List<V> view) {
        service.save(view);
    }
}
