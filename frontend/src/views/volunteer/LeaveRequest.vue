<template>
  <div class="min-h-screen bg-gray-50 p-6">
    <div class="container mx-auto max-w-4xl bg-white rounded-xl shadow-md p-8 h-full">
       <h1 class="text-xl font-bold mb-6 border-b border-gray-600 pb-2">Nouvelle Demande</h1>
      <div class="space-y-6">
        <div class="flex items-center space-x-6">
          <div class="w-1/3">
            <label class="block text-gray-600 mb-1">Date Début</label>
            <input type="date" class="border border-gray-300 p-3 rounded-lg w-full focus:ring-2 focus:ring-teal-500 focus:border-transparent">
          </div>
          <div class="w-1/3">
            <label class="block text-gray-600 mb-1">Date Fin</label>
            <input type="date" class="border border-gray-300 p-3 rounded-lg w-full focus:ring-2 focus:ring-teal-500 focus:border-transparent">
          </div>
          <div class="flex items-end h-full pt-5">
            <input type="checkbox" id="half-day" class="w-5 h-5 text-teal-500 rounded focus:ring-teal-500">
            <label for="half-day" class="text-gray-600 ml-2">Demi-journée</label>
          </div>
        </div>
        
        <div>
          <label class="block text-gray-600 mb-1">Type de Congé</label>
          <select class="border border-gray-300 p-3 rounded-lg w-full focus:ring-2 focus:ring-teal-500 focus:border-transparent">
            <option>Congé annuel </option>
            <option>Congé de maladie </option>
            <option>Congé d'apprentissage </option>
            <option>Congé de maternité </option>
            <option>Congé parental </option>
            <option>Congé familial </option>
            <option>Autre</option>
          </select>
        </div>
        
        <div>
          <label class="block text-gray-600 mb-1">Motifs</label>
          <textarea placeholder="Décrivez les motifs de votre demande..." class="border border-gray-300 p-3 rounded-lg w-full h-48 focus:ring-2 focus:ring-teal-500 focus:border-transparent"></textarea>
        </div>
        
        <div>
          <label class="block text-gray-600 mb-1">Joindre un justificatif</label>
          <div 
            class="border-2 border-dashed border-gray-300 rounded-lg p-6 text-center"
            @dragover.prevent
            @drop.prevent="handleDrop"
          >
            <input type="file" class="hidden" id="file-upload" ref="fileInput" @change="handleFileChange">
            <label for="file-upload" class="cursor-pointer">
              <div class="flex flex-col items-center justify-center">
                <svg class="w-12 h-12 text-gray-400 mb-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                    d="M7 16a4 4 0 01-.88-7.903A5 5 0 1115.9 6L16 6a5 5 0 011 9.9M15 13l-3-3m0 0l-3 3m3-3v12"/>
                </svg>
                <p class="text-gray-500">Glissez-déposez votre fichier ou <span class="text-teal-600 font-medium">parcourir</span></p>
                <p class="text-xs text-gray-400 mt-1">PDF, JPG ou PNG (max. 5MB)</p>
              </div>
            </label>

            <!-- Aperçu du fichier -->
            <div v-if="file" class="mt-4 text-sm text-gray-700">
              Fichier sélectionné : <strong>{{ file.name }}</strong>
            </div>
          </div>
        </div>
        
        <div class="flex justify-between mt-10">
          <button class="bg-red-700 text-white px-8 py-3 rounded-lg  transition duration-200 text-lg">Annuler</button>
          <button class="bg-blue-01 text-white px-8 py-3 rounded-lg transition duration-200  text-lg">Envoyer </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const file = ref(null)
const fileInput = ref(null)

function handleDrop(e) {
  const droppedFile = e.dataTransfer.files[0]
  if (droppedFile) {
    file.value = droppedFile
    if (fileInput.value) {
      fileInput.value.files = e.dataTransfer.files // injection dans l’input
    }
  }
}

function handleFileChange(e) {
  file.value = e.target.files[0]
}
</script>

<style scoped>
/* Styles pour le formulaire plein écran */
.min-h-screen {
  min-height: 100vh;
}

.container {
  height: calc(100vh - 48px); /* 48px = 3rem (p-6 top+bottom) */
}

/* Amélioration du sélecteur de date */
input[type="date"]::-webkit-calendar-picker-indicator {
  background-size: 20px;
  padding-left: 50%;
}

/* Style pour la zone de dépôt de fichier */
.border-dashed:hover {
  border-color: #0d9488;
  background-color: #f0fdfa;
}
</style>