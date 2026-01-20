/** @type {import('tailwindcss').Config} */
module.exports = {
  content: ['./templates/**.html',
            './static/*.js'
            ],
  theme: {
    extend: {
        colors: {
            'main' : '#ff4b2b',
            'secondary' : '#ff416c',
            'dark' : '#1b1a17',
            'light' : '#f6f5f7',
        },
    },
  },

  plugins: [],
}
