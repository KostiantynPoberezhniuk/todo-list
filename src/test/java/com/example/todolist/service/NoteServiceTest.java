package com.example.todolist.service;

import com.example.todolist.entity.Note;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NoteServiceTest {

    private NoteService service;

    @BeforeEach
    void setUp() {
        service = new NoteService();
    }

    @Test
    void listAll_returnsEmptyListInitially() {
        assertThat(service.listAll()).isEmpty();
    }

    @Test
    void add_assignsIdAndStoresNote() {
        Note note = new Note(null, "Title", "Content");

        Note saved = service.add(note);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("Title");
        assertThat(saved.getContent()).isEqualTo("Content");
        assertThat(service.listAll()).hasSize(1);
    }

    @Test
    void add_generatesDifferentIdsForDifferentNotes() {
        Note first = service.add(new Note(null, "A", "a"));
        Note second = service.add(new Note(null, "B", "b"));

        assertThat(first.getId()).isNotEqualTo(second.getId());
    }

    @Test
    void listAll_returnsAllAddedNotes() {
        service.add(new Note(null, "A", "a"));
        service.add(new Note(null, "B", "b"));
        service.add(new Note(null, "C", "c"));

        List<Note> all = service.listAll();

        assertThat(all).hasSize(3);
        assertThat(all).extracting(Note::getTitle).containsExactlyInAnyOrder("A", "B", "C");
    }

    @Test
    void getById_returnsNoteWhenExists() {
        Note saved = service.add(new Note(null, "Title", "Content"));

        Note found = service.getById(saved.getId());

        assertThat(found.getTitle()).isEqualTo("Title");
        assertThat(found.getContent()).isEqualTo("Content");
    }

    @Test
    void getById_throwsWhenNotFound() {
        assertThatThrownBy(() -> service.getById(999L))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("999");
    }

    @Test
    void update_changesTitleAndContent() {
        Note saved = service.add(new Note(null, "Old", "Old content"));

        Note updated = new Note(saved.getId(), "New", "New content");
        service.update(updated);

        Note fromService = service.getById(saved.getId());
        assertThat(fromService.getTitle()).isEqualTo("New");
        assertThat(fromService.getContent()).isEqualTo("New content");
    }

    @Test
    void update_throwsWhenNotFound() {
        Note ghost = new Note(999L, "Ghost", "Boo");

        assertThatThrownBy(() -> service.update(ghost))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("999");
    }

    @Test
    void deleteById_removesNote() {
        Note saved = service.add(new Note(null, "ToDelete", "..."));

        service.deleteById(saved.getId());

        assertThat(service.listAll()).isEmpty();
    }

    @Test
    void deleteById_throwsWhenNotFound() {
        assertThatThrownBy(() -> service.deleteById(999L))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessageContaining("999");
    }
}